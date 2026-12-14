package com.elearning.controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.List;

import jakarta.mail.MessagingException;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.exception.ResourceNotFoundException;
import com.elearning.model.UserModel;
import com.elearning.service.MailService;
import com.elearning.service.SessionAndUserLogService;
import com.elearning.service.TrainerService;
import com.elearning.service.UserService;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@RestController
@CrossOrigin()
public class TrainerController {

	@Autowired
	private TrainerService trainerService;

	@Autowired
	private UserService userService;
	
	@Autowired
	private MailService mailService;

	@Value("${app.upload-path:E:/apache-tomcat-8.5.88/webapps/Hibirlearning/assets}")
	private String uploadPath;

	@Autowired
	private SessionAndUserLogService sessionService;

	@GetMapping({"/listTrainers"})
	public List<User> getTrainers(String userRole) {
		userRole = "TRAINER";
		return trainerService.getTrainers(userRole);
	}

	@PostMapping({ "/registerNewTrainer" })
	public ResponseEntity<String> registerNewUser(@RequestParam(name = "userImage") MultipartFile file,
			@RequestParam(name = "user") String user, @RequestParam(name = "userName") String userName)
			throws IOException, JacksonException, MessagingException {

		User userData = new ObjectMapper().readValue(user, User.class);
		userData.setUserName(userData.getUserName().toLowerCase());
		User checkUser = trainerService.getUserByPhoneAndUsername(userData.getUserName(), userData.getUserPhone());

		if (checkUser == null) {
			if (userData.getTrainerType().equalsIgnoreCase("Internal")) {
				UserModel userModel = userService.getEmployeeDetail(userData.getEmployeeId());
				if (userModel.getEmail() == null) {
					throw new ResourceNotFoundException("No employee found with ID: " + userData.getEmployeeId());
				}
				if (userModel.getEmail() != null) {
					if (!userModel.getEmail().equalsIgnoreCase(userData.getUserName())) {
						throw new ResourceNotFoundException("User Email not correct: " + userData.getUserName());
					}
					userData.copyModel(userModel);
				}
			}

			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String filename = userData.getUserName() + "." + extension;
			Path FileNameAndPath = Paths.get(uploadPath, "userImages", filename);

			try {

				Files.write(FileNameAndPath, file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			userData.setUserImage(filename);
			userData.setUserStatus(1);
			mailService.sendEmail(userData);
			trainerService.registerNewTrainer(userData);

			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction(" Registered New Trainer " + userData.getUserName() + ".");
			User users = new User();
			users.setUserName(userName);
			userLog.setUser(users);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping({ "/updateTrainer/{userName}" })
	public ResponseEntity<String> updateTrainer(@RequestParam(name = "userImage", required = false) MultipartFile file,
			@PathVariable("userName") String userName, @RequestParam(name = "user") String user,
			@RequestParam(name = "userName") String makerId)
			throws IOException, JacksonException, UnsupportedEncodingException, MessagingException {

		User userData = new ObjectMapper().readValue(user, User.class);
		User checkUser = trainerService.getByusername(userName.toLowerCase());

		if (checkUser != null) {

			if (checkUser.getTrainerType().equalsIgnoreCase("Internal")) {
				UserModel userModel = userService.getEmployeeDetail(userData.getEmployeeId());
				if (userModel.getEmail() == null) {
					throw new ResourceNotFoundException("No employee found with ID: " + userData.getEmployeeId());
				}
				if (userModel.getEmail() != null) {
					if (!userModel.getEmail().equalsIgnoreCase(userData.getUserName())) {
						throw new ResourceNotFoundException("User Email not correct: " + userData.getUserName());
					}
					userData.copyModel(userModel);
				}
			}

			if (file != null) {

				String extension = FilenameUtils.getExtension(file.getOriginalFilename());
				String filename = userName + "." + extension;
				Path FileNameAndPath = Paths.get(uploadPath, "userImages", filename);

				try {

					Files.write(FileNameAndPath, file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				checkUser.setUserImage(filename);
			}
			userData.setUserStatus(1);
			checkUser.setUserStatus(userData.getUserStatus());

			if (!checkUser.getTrainerType().equalsIgnoreCase("Internal")) {
				checkUser.setUserAdress(userData.getUserAdress());
				checkUser.setUserBiography(userData.getUserBiography());
				checkUser.setUserProfession(userData.getUserProfession());
				checkUser.setUserFirstName(userData.getUserFirstName());
				checkUser.setUserGender(userData.getUserGender());
				checkUser.setUserLastName(userData.getUserLastName());
				checkUser.setUserPhone(userData.getUserPhone());
			}
			userService.updateTrainer(checkUser);

			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction(" Updated Trainer " + checkUser.getUserName() + " data!");
			User users = new User();
			users.setUserName(userName);
			userLog.setUser(users);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@DeleteMapping("/deleteuser/{userName}/{makerId}")
	public ResponseEntity<String> deleteTrainer(@PathVariable("userName") String userName,
			@PathVariable("makerId") String makerId) {
		trainerService.deleteTrainer(userName);

		UserLog userLog = new UserLog();
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		userLog.setAction(" Deleted User " + userName + ".");
		User users = new User();
		users.setUserName(makerId);
		userLog.setUser(users);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return new ResponseEntity<>(HttpStatus.OK);
	}

}
