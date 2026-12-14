package com.elearning.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.entity.Settings;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.service.CustomizationService;
import com.elearning.service.SessionAndUserLogService;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@RestController
@CrossOrigin()
public class CustomizationController {
	@Autowired
	private CustomizationService customizeService;

	@Value("${app.upload-path:E:/apache-tomcat-8.5.88/webapps/Hibirlearning/assets}")
	private String uploadPath;

	private Path getSliderUploadDir() {
		return Paths.get(uploadPath, "Sliders");
	}

	@Autowired
	private SessionAndUserLogService sessionService;

	@GetMapping({ "/getSettings" })
	public List<Settings> getSettings() {
		return customizeService.getSettings();
	}

	@PutMapping("/updatePageTitle")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> updatePageTitle(@RequestParam(name = "pageData") String pageData,
			@RequestParam(name = "pageId") Long settingId, @RequestParam(name = "userName") String userName)
			throws IOException, JacksonException {

		Settings settingData = new ObjectMapper().readValue(pageData, Settings.class);
		Settings checkTitle = customizeService.getSettingById(settingId);
		UserLog userLog = new UserLog();
		if (checkTitle != null) {

			customizeService.updatePageTitle(checkTitle, settingData);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Changed System Name From " + checkTitle.getPageTitle() + " To " + settingData.getPageTitle());
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping("/updateContactUsAddress")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> updateContactUsAddress(@RequestParam(name = "address") String addressData,
			@RequestParam(name = "addressId") Long addressId, @RequestParam(name = "userName") String userName)
			throws IOException, JacksonException {

		Settings settingData = new ObjectMapper().readValue(addressData, Settings.class);
		Settings checkAddress = customizeService.getSettingById(addressId);
		UserLog userLog = new UserLog();
		if (checkAddress != null) {

			customizeService.updateContactUsAddress(checkAddress, settingData);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Changed Address From " + checkAddress.getAddress() + " To " + settingData.getAddress());
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping("/updateSocialLinks")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> updateSocialLinks(@RequestParam(name = "socialLinkData") String pageData,
			@RequestParam(name = "userName") String userName, @RequestParam(name = "socialLinkId") Long settingId,
			@RequestParam(name = "lastModified") String lastModified) throws IOException, JacksonException {

		Settings checkTitle = customizeService.getSettingById(settingId);
		UserLog userLog = new UserLog();
		if (checkTitle != null) {
			customizeService.updateSocialLinks(checkTitle, pageData, lastModified);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Changed SocialLink Addresses");
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping("/updateAboutUs")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> updateAboutUs(@RequestParam(name = "aboutUs") String settings,
			@RequestParam(name = "aboutUsId") Long settingId, @RequestParam(name = "userName") String userName)
			throws IOException, JacksonException {

		Settings settingData = new ObjectMapper().readValue(settings, Settings.class);
		Settings checkSettings = customizeService.getSettingById(settingId);
		UserLog userLog = new UserLog();
		if (checkSettings != null) {
			checkSettings.setSystemInfo(settingData.getSystemInfo());
			checkSettings.setMission(settingData.getMission());
			checkSettings.setVission(settingData.getVission());
			customizeService.saveSettings(checkSettings);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Changed System Misson And Vision");
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping("/updateSliderImage/{settingId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> updateSliderImage(@PathVariable("settingId") Long settingId,
			@RequestParam(name = "image") MultipartFile file, @RequestParam(name = "lastDate") String lastDate,
			@RequestParam(name = "userName") String userName, @RequestParam(name = "sliderName") String sliderName)
			throws IOException, JacksonException {

		Settings settingCheck = customizeService.getBySettingId(settingId);
		int slidername = Integer.parseInt(sliderName);
		if (settingCheck != null) {

			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String filename = sliderName + "." + extension;
			UserLog userLog = new UserLog();
			if (slidername == 4)
				filename = "admin" + sliderName + "." + extension;
			if (slidername == 5)
				filename = "trainer" + sliderName + "." + extension;
			if (slidername == 6)
				filename = "trainee" + sliderName + "." + extension;

			Path FileNameAndPath = getSliderUploadDir().resolve(filename);
			try {

				Files.write(FileNameAndPath, file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			settingCheck.setLastModified(lastDate);
			if (slidername == 1) {
				settingCheck.setSliderImage1(filename);
				customizeService.updateSliderImage(settingCheck);
			}

			if (slidername == 3) {
				settingCheck.setSliderImage3(filename);
				customizeService.updateSliderImage(settingCheck);
			}
			if (slidername == 2) {
				settingCheck.setSliderImage2(filename);
				customizeService.updateSliderImage(settingCheck);
			}

			if (slidername == 4) {
				settingCheck.setAdminManual(filename);
				customizeService.updateSliderImage(settingCheck);
			}
			if (slidername == 5) {
				settingCheck.setTrainerManual(filename);
				customizeService.updateSliderImage(settingCheck);
			}
			if (slidername == 6) {
				settingCheck.setTraineeManual(filename);
				customizeService.updateSliderImage(settingCheck);
			}
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Changed System Slider");
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping("/changeLogoImage/{settingId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> changeLogoImage(@PathVariable("settingId") Long settingId,
			@RequestParam(name = "image") MultipartFile file, @RequestParam(name = "lastDate") String lastDate,
			@RequestParam(name = "userName") String userName) throws IOException, JacksonException {

		Settings settingData = new ObjectMapper().readValue(lastDate, Settings.class);
		Settings settingCheck = customizeService.getBySettingId(settingId);

		if (settingCheck != null) {

			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String imageName = "logo";
			String filename = imageName + "." + extension;
			Path FileNameAndPath = getSliderUploadDir().resolve(filename);
			try {

				Files.write(FileNameAndPath, file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			settingCheck.setLastModified(settingData.getLastModified());
			settingCheck.setLogo(filename);

			customizeService.updateLogoImage(settingCheck);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			UserLog userLog = new UserLog();
			userLog.setAction("Changed System Logo");
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}
}
