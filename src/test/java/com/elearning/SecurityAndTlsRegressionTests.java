package com.elearning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.elearning.dao.RoleDao;
import com.elearning.dao.UserDao;
import com.elearning.entity.JwtRequest;
import com.elearning.entity.Role;
import com.elearning.entity.User;
import com.elearning.model.CustomRestTemplate;
import com.elearning.util.TokenGenerator;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@ActiveProfiles("test")
class SecurityAndTlsRegressionTests {

    @Autowired
    private WebApplicationContext wac;

    @Autowired
    private UserDao userDao;

    @Autowired
    private RoleDao roleDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(wac)
                .apply(springSecurity())
                .build();

        Role adminRole = roleDao.findById("ADMIN").orElseGet(() -> {
            Role r = new Role();
            r.setRoleName("ADMIN");
            r.setRoleDescription("Administrator");
            return roleDao.save(r);
        });

        String testUser = "securitytest@hibretbank.com.et";
        if (userDao.findByuserNameIgnoreCase(testUser) == null) {
            User user = new User();
            user.setUserName(testUser);
            user.setUserFirstName("Security");
            user.setUserLastName("Tester");
            user.setUserPassword(passwordEncoder.encode("StrongPass!123"));
            user.setUserStatus(1);
            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            user.setRole(roles);
            userDao.save(user);
        }
    }

    @Test
    void permitAllEndpointsRemainAccessibleAndProtectedEndpointsRequireAuth() throws Exception {
        mockMvc.perform(get("/testone"))
                .andExpect(status().isOk())
                .andExpect(content().string("Successfully Deployed"));

        mockMvc.perform(get("/listUsers"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/getCategory"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/getSessionData"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void authenticateHidesPasswordInJsonAndLogoutRevokesJwt() throws Exception {
        JwtRequest login = new JwtRequest();
        login.setUserName("securitytest");
        login.setUserPassword("StrongPass!123");

        MvcResult authResult = mockMvc.perform(post("/authenticate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(login)))
                .andExpect(status().isOk())
                .andReturn();

        JsonNode root = objectMapper.readTree(authResult.getResponse().getContentAsString());
        String token = root.get("jwtToken").asString();
        assertNotNull(token);
        assertFalse(token.isBlank());

        JsonNode userNode = root.get("user");
        assertNotNull(userNode);
        assertFalse(userNode.has("userPassword"), "Password hash must not be serialized in JwtResponse");

        // Valid JWT accesses protected ADMIN endpoint
        mockMvc.perform(get("/getSessionData")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

        // Logout revokes the token
        mockMvc.perform(put("/logoutUser/securitytest@hibretbank.com.et")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

        // Replaying the revoked JWT must fail with 401
        mockMvc.perform(get("/getSessionData")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void customRestTemplateEnforcesTls12And13WithoutGlobalBypass() throws Exception {
        HostnameVerifier before = HttpsURLConnection.getDefaultHostnameVerifier();
        SSLSocketFactory defaultBefore = HttpsURLConnection.getDefaultSSLSocketFactory();

        CustomRestTemplate restTemplate = new CustomRestTemplate();

        assertEquals(before, HttpsURLConnection.getDefaultHostnameVerifier(),
                "Global HostnameVerifier must not be mutated");
        assertEquals(defaultBefore, HttpsURLConnection.getDefaultSSLSocketFactory(),
                "Global SSLSocketFactory must not be mutated");
        assertNotEquals(true, before.verify("invalid.example.com", null) && before.getClass().getName().contains("CustomRestTemplate"));

        ClientHttpRequest req = restTemplate.getRequestFactory()
                .createRequest(URI.create("https://localhost:8443/test"), HttpMethod.GET);
        // Inspect the underlying HttpsURLConnection via reflection or simple factory check
        java.lang.reflect.Field connField = req.getClass().getDeclaredField("connection");
        connField.setAccessible(true);
        HttpURLConnection rawConn = (HttpURLConnection) connField.get(req);
        assertTrue(rawConn instanceof HttpsURLConnection);
        // Trigger prepareConnection cleanly
        java.lang.reflect.Method prepareMethod = restTemplate.getRequestFactory().getClass()
                .getDeclaredMethod("prepareConnection", HttpURLConnection.class, String.class);
        prepareMethod.setAccessible(true);
        prepareMethod.invoke(restTemplate.getRequestFactory(), rawConn, "GET");

        SSLSocketFactory configuredFactory = ((HttpsURLConnection) rawConn).getSSLSocketFactory();
        try (SSLSocket socket = (SSLSocket) configuredFactory.createSocket()) {
            List<String> enabled = Arrays.asList(socket.getEnabledProtocols());
            assertFalse(enabled.contains("TLSv1"), "TLS 1.0 must be disabled");
            assertFalse(enabled.contains("TLSv1.1"), "TLS 1.1 must be disabled");
            assertFalse(enabled.contains("SSLv3"), "SSLv3 must be disabled");
            assertTrue(enabled.contains("TLSv1.2") || enabled.contains("TLSv1.3"),
                    "TLS 1.2 or TLS 1.3 must be enabled");
        }
    }

    @Test
    void nonAdminUserGetsForbiddenOnAdminEndpointsAndRefreshTokenWorks() throws Exception {
        Role userRole = roleDao.findById("USER").orElseGet(() -> {
            Role r = new Role();
            r.setRoleName("USER");
            r.setRoleDescription("Student");
            return roleDao.save(r);
        });

        String studentUser = "studenttest@hibretbank.com.et";
        if (userDao.findByuserNameIgnoreCase(studentUser) == null) {
            User user = new User();
            user.setUserName(studentUser);
            user.setUserFirstName("Student");
            user.setUserLastName("Tester");
            user.setUserPassword(passwordEncoder.encode("StudentPass!123"));
            user.setUserStatus(1);
            Set<Role> roles = new HashSet<>();
            roles.add(userRole);
            user.setRole(roles);
            userDao.save(user);
        }

        JwtRequest login = new JwtRequest();
        login.setUserName("studenttest");
        login.setUserPassword("StudentPass!123");

        MvcResult authResult = mockMvc.perform(post("/authenticate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(login)))
                .andExpect(status().isOk())
                .andReturn();

        String token = objectMapper.readTree(authResult.getResponse().getContentAsString())
                .get("jwtToken").asString();

        // Non-ADMIN calling ADMIN-only endpoint must receive 403 Forbidden
        mockMvc.perform(get("/getSessionData")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());

        // Existing /refershToken endpoint remains compatible
        MvcResult refreshResult = mockMvc.perform(get("/refershToken")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andReturn();

        JsonNode refreshNode = objectMapper.readTree(refreshResult.getResponse().getContentAsString());
        assertFalse(refreshNode.get("jwtToken").asString().isBlank());
    }

    @Test
    void poi5AndTokenGeneratorWorkWithJava17() throws Exception {
        String random = TokenGenerator.make(16);
        assertEquals(16, random.length());

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (XSSFWorkbook wb = new XSSFWorkbook()) {
            XSSFSheet sheet = wb.createSheet("Users");
            XSSFRow row = sheet.createRow(0);
            row.createCell(0).setCellValue("EMP001");
            row.createCell(1).setCellValue("user@hibretbank.com.et");
            wb.write(out);
        }

        try (XSSFWorkbook readWb = new XSSFWorkbook(new ByteArrayInputStream(out.toByteArray()))) {
            assertEquals("EMP001", readWb.getSheetAt(0).getRow(0).getCell(0).toString());
        }
    }
}
