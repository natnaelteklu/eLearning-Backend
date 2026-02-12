package com.elearning.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.MessagingException;

import org.apache.commons.io.FilenameUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.entity.Notification;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.exception.ExcelValidationException;
import com.elearning.exception.ResourceNotFoundException;
import com.elearning.model.SecurityUtils;
import com.elearning.model.SendEmailModel;
import com.elearning.model.UserModel;
import com.elearning.service.MailService;
import com.elearning.service.NotificationService;
import com.elearning.service.SessionAndUserLogService;
import com.elearning.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import net.bytebuddy.utility.RandomString;

@RestController
@CrossOrigin()
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private MailService mailService;

	@Value("${app.upload-path}")
	private String uploadDir;

	@Autowired
	private SessionAndUserLogService sessionService;

	@GetMapping({ "/listStudents" })
	public List<User> getStudents(String userRole) {
		userRole = "USER";
		return userService.getStudents(userRole);
	}

	@GetMapping({ "/countAdmin" })
	public Long listAdmins(String userRole) {
		userRole = "ADMIN";
		return userService.getAdmins(userRole);
	}

	@GetMapping("/currentusername")
	public String currentUserName(Principal principal) {
		return principal.getName();
	}

	@GetMapping({ "/getbyusername/{userName}" })
	public User getStudentbyUsername(@RequestParam("userName") String username) {

		return userService.getByusername(username);
	}

	@GetMapping({ "/getbyuserName/{userName}" })
	public User getStudentbyuserName(@PathVariable("userName") String username) {

		return userService.getByusername(username);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping({ "/addRemoveRoleForUser/{userName}/{type}" })
	public User addRoleForUser(@PathVariable("userName") String username, @PathVariable("type") long type,
			@RequestBody String roleID) throws Exception {
		return userService.addRoleForUser(username, type, roleID);
	}

	@PostMapping({ "/verifyuser" })
	public Boolean verifyUser(@RequestParam("code") String code) {
		return userService.verify(code);
	}

	@PutMapping({ "/verifyCode" })
	public Boolean verifyUser(@RequestParam(name = "code") String code,
			@RequestParam(name = "userName") String userName, @RequestParam(name = "password") String password) {
		return userService.verifyCode(code, userName, password);
	}

	@GetMapping({ "/getcodebyusername/{userName}" })
	public User getcodebyusername(@PathVariable("userName") String username) {

		return userService.getByusername(username);
	}

	@PostMapping("/forgotPassword")
	public ResponseEntity<String> forgotPassword(@RequestParam(name = "userName") String userName)
			throws IOException, JsonProcessingException, UnsupportedEncodingException, MessagingException {
		User checkUserEmail = userService.getByusernameAndEnabled(userName);

		if (checkUserEmail != null) {
			String number = RandomString.make(10);
			checkUserEmail.setVerifcationCode(String.valueOf(number));
			mailService.sendCode(checkUserEmail);
			userService.saveForgotUser(checkUserEmail);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping({ "/registerNewUser" })
	public ResponseEntity<String> registerNewUser(@RequestParam(name = "user") String user)
			throws IOException, JsonProcessingException, UnsupportedEncodingException, MessagingException {
		User userData = new ObjectMapper().readValue(user, User.class);
		userData.setUserName(userData.getUserName().toLowerCase());
		User checkUser = userService.getByusername(userData.getUserName().toLowerCase());

		if (checkUser == null) {
			UserModel userModel = null;
			try {
				userModel = userService.getEmployeeDetail(userData.getEmployeeId());
			} catch (Exception e) {
				throw new ResourceNotFoundException(
						"Error in conncetion while fetching employee info from HR Database!");
			}
			if (userModel.getEmail() == null) {
				throw new ResourceNotFoundException("No employee found with ID: " + userData.getEmployeeId());
			}
			if (userModel.getEmail() != null) {
				if (!userModel.getEmail().equalsIgnoreCase(userData.getUserName())) {
					throw new ResourceNotFoundException("User Email not correct: " + userData.getUserName());
				}
				userData.copyModel(userModel);
			}

			String randomCode = RandomString.make(64);
			userData.setVerifcationCode(randomCode);
			mailService.sendVerificationEmail(userData);
			userService.registerNewUser(userData);

			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping({ "/sendStudentEmail/{userName}" })
	public ResponseEntity<String> sendStudentEmail(@PathVariable("userName") String username) {
		return userService.sendStudentEmail(username);
	}

	@PostMapping({ "/registerUser" })
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> registerUser(@RequestParam(name = "user") String user,
			@RequestParam(name = "userName") String userName)
			throws IOException, JsonProcessingException, UnsupportedEncodingException, MessagingException {

		User userData = new ObjectMapper().readValue(user, User.class);
		userData.setUserName(userData.getUserName().toLowerCase());
		User checkUser = userService.getByusername(userData.getUserName());
		if (checkUser != null) {
			throw new ResourceNotFoundException("User with this username already exists.");
		}

		UserModel userModel = null;
		try {
			userModel = userService.getEmployeeDetail(userData.getEmployeeId());
		} catch (Exception e) {
			throw new ResourceNotFoundException("Error in conncetion while fetching employee info from HR Database!");
		}
		if (userModel.getEmail() == null) {
			throw new ResourceNotFoundException("No employee found with ID: " + userData.getEmployeeId());
		}
		if (userModel.getEmail() != null) {
			if (!userModel.getEmail().equalsIgnoreCase(userData.getUserName())) {
				throw new ResourceNotFoundException("User Email not correct: " + userData.getUserName());
			}
			userData.copyModel(userModel);
		}

		mailService.sendStudentEmail(userData);
		userData.setUserStatus(1);
		userService.registerNewUser(userData);
		UserLog userLog = new UserLog();
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		userLog.setAction(" Registered New Student " + userData.getUserName() + ".");
		User users = new User();
		users.setUserName(userName);
		userLog.setUser(users);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return new ResponseEntity<>(HttpStatus.OK);

	}

	@PutMapping({ "/updateStudent/{userName}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('USER')")
	public ResponseEntity<String> updateStudent(@PathVariable("userName") String userName,
			@RequestParam(name = "user") String user, @RequestParam(name = "userUserName") String userUserName)
			throws IOException, JsonProcessingException, UnsupportedEncodingException, MessagingException {

		User userData = new ObjectMapper().readValue(user, User.class);
		User checkUser = userService.getByusername(userName.toLowerCase());

		if (checkUser != null) {
			UserModel userModel = null;
			try {
				userModel = userService.getEmployeeDetail(userData.getEmployeeId());
			} catch (Exception e) {
				throw new ResourceNotFoundException(
						"Error in conncetion while fetching employee info from HR Database!");
			}
			if (userModel.getEmail() == null) {
				throw new ResourceNotFoundException("No employee found with ID: " + userData.getEmployeeId());
			}
			if (userModel.getEmail() != null) {
				if (!userModel.getEmail().equalsIgnoreCase(userData.getUserName())) {
					throw new ResourceNotFoundException("User Email not correct: " + userData.getUserName());
				}
				userData.copyModel(userModel);
			}

			checkUser.setUserStatus(1);
			checkUser.setManagerEmail(userData.getManagerEmail());
			userService.updateStudent(checkUser);

			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction(" Updated Student " + userData.getUserName() + " Data!");
			User users = new User();
			users.setUserName(userUserName);
			userLog.setUser(users);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping("/updateuserStatus/{id}/{userName}")
	@PreAuthorize("hasRole('ADMIN')")
	public void updateStatus(@PathVariable("id") String userName, @PathVariable("userName") String makerId,
			@RequestBody int status) {
		User userData = userService.getByusername(userName);
		userData.setUserStatus(status);
		userService.saveUser(userData);
		String stat = "Inactive";
		if (status == 1) {
			stat = "Active";
		}
		UserLog userLog = new UserLog();
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		userLog.setAction(" Changed User " + userData.getUserName() + " Status to " + stat);
		User users = new User();
		users.setUserName(makerId);
		userLog.setUser(users);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
	}

	@GetMapping({ "/countstudents" })
	public Long countStudents() {
		return userService.countStudent();
	}

	@GetMapping({ "/searchUsers/{userName}" })
	public List<User> searchUsers(@PathVariable("userName") String userName) {
		return userService.searchUsers(userName);
	}

	@GetMapping({ "/listUsers" })
	public List<User> getUsers() {
		return userService.getUsers();
	}

	@PutMapping("/updateAccount/{userName}")
	public User updateAccount(@PathVariable String userName, @RequestBody User user) {
		return userService.updateAccount(user, userName);
	}

	@PutMapping("/changePassword/{userName}")
	public User changePassword(@PathVariable String userName, @RequestBody User user) {
		return userService.changePassword(userName, user);
	}

	@PutMapping("/updateImage/{userName}")
	public ResponseEntity<String> updateImage(@PathVariable("userName") String userName,
			@RequestParam(name = "image") MultipartFile file, @RequestParam(name = "lastDate") String lastDate)
			throws IOException, JsonProcessingException {

		User userData = new ObjectMapper().readValue(lastDate, User.class);
		User userCheck = userService.getByusername(userName);

		if (userCheck != null) {

			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String filename = userName + "." + extension;
			Path FileNameAndPath = Paths.get(uploadDir + "/userImages", filename);

			try {

				Files.write(FileNameAndPath, file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			userCheck.setLastModified(userData.getLastModified());
			userCheck.setUserImage(filename);

			userService.updateImage(userCheck);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping("/getFreeUsers/{courseId}")
	public List<User> getUsersToEnroll(@PathVariable(name = "courseId") Long courseId) {
		return userService.getUsersToEnroll(courseId);

	}

	@GetMapping("/getUserByPreCourseId/{courseId}")
	public List<User> getUserByPreCourseId(@PathVariable(name = "courseId") Long courseId) {
		return userService.getUserByPreCourseId(courseId);

	}

	@PostMapping("/addAdmin")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> addAdmin(@RequestParam(name = "adminAddForm") String admin,
			@RequestParam(name = "profileImage") MultipartFile profileImage,
			@RequestParam(name = "userName") String userName)
			throws JsonMappingException, JsonProcessingException, UnsupportedEncodingException, MessagingException {
		User data = new ObjectMapper().readValue(admin, User.class);
		data.setUserName(data.getUserName().toLowerCase());
		User checkUser = userService.getUserByPhoneAndUsername(data.getUserName(), data.getUserPhone());
		if (checkUser == null) {
			UserModel userModel = null;
			try {
				userModel = userService.getEmployeeDetail(data.getEmployeeId());
			} catch (Exception e) {
				throw new ResourceNotFoundException(
						"Error in conncetion while fetching employee info from HR Database!");
			}
			if (userModel.getEmail() == null) {
				throw new ResourceNotFoundException("No employee found with ID: " + data.getEmployeeId());
			}

			if (userModel.getEmail() != null) {
				if (!userModel.getEmail().equalsIgnoreCase(data.getUserName())) {
					throw new ResourceNotFoundException("User Email not correct: " + data.getUserName());
				}
				data.copyModel(userModel);
			}

			String extension = FilenameUtils.getExtension(profileImage.getOriginalFilename());

			String filename = data.getUserName() + RandomString.make(5) + "." + extension;
			Path FileNameAndPath = Paths.get(uploadDir + "/userImages", filename);

			try {

				Files.write(FileNameAndPath, profileImage.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			data.setUserImage(filename);

			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Registered New Admin " + data.getUserName());
			User users = new User();
			users.setUserName(userName);
			userLog.setUser(users);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			userService.addAdmin(data);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}

	}

	@GetMapping({ "/listAdmins" })
	public List<User> getAdmins(String userRole) {
		userRole = "ADMIN";
		return userService.getStudents(userRole);
	}

	@PostMapping("/saveExcelUserList/{userName}")
	public ResponseEntity<String> mapReapExcelDatatoDB(@RequestParam("file") MultipartFile reapExcelDataFile,
			@PathVariable String userName)
			throws IOException, MessagingException, InterruptedException {

		List<User> tempStudentList = new ArrayList<User>();
		XSSFWorkbook workbook = new XSSFWorkbook(reapExcelDataFile.getInputStream());
		XSSFSheet worksheet = workbook.getSheetAt(0);
		String regex = "^(.+)@(hibretbank)(.com)(.et)$";
		Pattern pattern = Pattern.compile(regex);
		Set<String> seenEmails = new HashSet<>();
		for (int i = 1; i <= worksheet.getLastRowNum(); i++) {
		    XSSFRow row = worksheet.getRow(i);
		    if (row == null || row.getCell(1) == null) continue;
		    String email = row.getCell(1).toString().trim().toLowerCase();
		    if (seenEmails.contains(email)) {
		        workbook.close();
		        throw new ExcelValidationException("Duplicate email found at row " + (i + 1) + ", column 1");
		    }
		    seenEmails.add(email);
		}
		
       List<Notification> notifications = new ArrayList<>();
		// Check if the email is outlook email else return error
		for (int i = 1; i <= worksheet.getLastRowNum(); i++) {
			XSSFRow row = worksheet.getRow(i);
			XSSFCell cell0 = row.getCell(0);
			XSSFCell cell1 = row.getCell(1);
			XSSFCell cell2 = row.getCell(2);
			XSSFCell cell3 = row.getCell(3);

			String empId = (cell0 != null) ? cell0.toString() : "";
			String email = (cell1 != null) ? cell1.toString().trim().toLowerCase() : "";
			String password = (cell2 != null) ? cell2.toString() : "";
			String managerEmail = (cell3 != null) ? cell3.toString().trim().toLowerCase() : "";


			if (email == null || email.isEmpty()) {
				workbook.close();
				throw new ExcelValidationException("Empty Email at row " + (i + 1) + ", column 2");
			}

			if (empId == null || email.isEmpty()) {
				workbook.close();
				throw new ExcelValidationException("Empty Employee ID at row " + (i + 1) + ", column 1");
			}

			if (password == null || email.isEmpty()) {
				workbook.close();
				throw new ExcelValidationException("Empty Password at row " + (i + 1) + ", column 3");
			}

//			if (managerEmail == null || managerEmail.isEmpty()) {
//				workbook.close();
//				throw new ExcelValidationException("Empty Supervisor email at row " + (i + 1) + ", column 4");
//			}

			Matcher matcher = pattern.matcher(email);
			Matcher matcher2 = pattern.matcher(managerEmail);
			
			if (!matcher.matches()) {
				Notification notify = new Notification();
				notify.setContent("Invalid email format at row " + (i + 1) + ", column 2: " + email);
				notifications.add(notify);
				continue;
				//throw new ExcelValidationException();
			}
			if ((managerEmail != "") && !matcher2.matches()) {
				Notification notify = new Notification();
				notify.setContent("Invalid supervisor email format at row " + (i + 1) + ", column 4: " + email);
				notifications.add(notify);
				continue;
//				throw new ExcelValidationException(
//						"Invalid supervisor email format at row " + (i + 1) + ", column 4: " + email);
			}

			User tempStudent = new User();
			tempStudent.setEmployeeId(empId);
			tempStudent.setUserName(email);
			tempStudent.setUserStatus(1);
			tempStudent.setUserPassword(password);
			tempStudent.setManagerEmail(managerEmail);
			tempStudentList.add(tempStudent);
		}
		// empID, username, password
		userService.saveListOfUsers(tempStudentList,notifications);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/getEmployeeDetails/{empid}")
	public UserModel getErpUserDetails(@PathVariable(name = "empid") String employeeId) {
		return userService.getEmployeeDetail(employeeId);
	}

	// submitEmail
	@PostMapping({ "/submitEmail" })
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> submitEmail(@RequestBody List<SendEmailModel> emailList)
			throws UnsupportedEncodingException, MessagingException, JsonMappingException, JsonProcessingException {
		userService.submitEmail(emailList);
		return new ResponseEntity<>(HttpStatus.OK);
	}
}
