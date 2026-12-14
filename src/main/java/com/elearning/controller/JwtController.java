package com.elearning.controller;

import java.text.SimpleDateFormat;
import java.util.Date;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.elearning.entity.JwtRequest;
import com.elearning.entity.JwtResponse;
import com.elearning.entity.Sessions;
import com.elearning.jwt.util.JwtUtil;
import com.elearning.service.JwtService;
import com.elearning.service.SessionAndUserLogService;

import io.jsonwebtoken.ExpiredJwtException;

@RestController
@CrossOrigin()
public class JwtController {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private JwtUtil jwtUtil;
   
	@Autowired
	private SessionAndUserLogService sessionService;
	
    @PostMapping({"/authenticate"})
    public JwtResponse createJwtToken(@RequestBody JwtRequest jwtRequest) throws Exception {
        return jwtService.createJwtToken(jwtRequest);
    }
    
    @GetMapping({"/refershToken"})
    public JwtResponse refershToken(HttpServletRequest request) throws Exception {
    	final String requestTokenHeader = request.getHeader("Authorization");
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa");
        String username = null;
        String jwtToken = null;
        Date expiration = null;
        if (requestTokenHeader != null && requestTokenHeader.startsWith("Bearer ")) {
            jwtToken = requestTokenHeader.substring(7);
            try {
                username = jwtUtil.getUsernameFromToken(jwtToken);
                expiration = jwtUtil.getExpirationDateFromToken(jwtToken);
                Sessions session = sessionService.getSessionByUserName(username);
                if(session!=null) {
                   session.setSessionExpiresAt(sdf.format(expiration));
                   sessionService.addSession(session);
                }
                return jwtService.refreshToken(username); 
                }
               
            catch (IllegalArgumentException e) {
                System.out.println("Unable to get JWT Token");
            } catch (ExpiredJwtException e) {
                System.out.println("JWT Token has expired");
            } 
            
        }
       return null;
    }
    
    
}
