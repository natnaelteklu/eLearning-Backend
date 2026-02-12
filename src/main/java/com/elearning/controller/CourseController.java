package com.elearning.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.dao.CourseDao.TrainerByCourseCount;
import com.elearning.entity.Course;
import com.elearning.entity.CourseCategory;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.CourseModel;
import com.elearning.service.CourseService;
import com.elearning.service.SessionAndUserLogService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@CrossOrigin()
public class CourseController {

	@Autowired
	private CourseService courseService;

	@Autowired
	private SessionAndUserLogService sessionService;

	@Value("${app.upload-path}")
	private String uploadCourse;
	
	int name = 0;
	int names = 0;

	public void uploadFile(MultipartFile file, String courseData) {
		try {

			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String filename = courseData + name + "." + extension;
			Path FileNameAndPath = Paths.get(uploadCourse+"/CourseFile", filename);
			Files.write(FileNameAndPath, file.getBytes());

		} catch (Exception e) {
			throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
		}
	}

	// COURSE WITH ONE FILE
	@PostMapping({ "/addNewCourse" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> registerNewUser(@RequestParam(name = "courseFile") MultipartFile file,
			@RequestParam(name = "course") String course, @RequestParam(name = "userName") String userName)
			throws IOException, JsonProcessingException {

		CourseModel courseData = new ObjectMapper().readValue(course, CourseModel.class);
		Course checkCourse = courseService.getByTitle(courseData.getTitle());

		if (checkCourse == null) {
			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Added New Course " + courseData.getTitle());
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);

			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String filename = courseData.getTitle() + "." + extension;
			Path FileNameAndPath = Paths.get(uploadCourse+"/CourseFile", filename);

			try {

				Files.write(FileNameAndPath, file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			courseData.setThumbnail(filename);
			Course courseAdd = new Course(courseData);
			courseService.registerNewCourse(courseAdd);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	// COURSE WITH TWO FILE
	@PostMapping({ "/registerNewCourse" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> registerNewUser(@RequestParam(name = "courseFile") MultipartFile[] files,
			@RequestParam(name = "course") String course, @RequestParam(name = "userName") String userName)
			throws IOException, JsonProcessingException {

		CourseModel courseData = new ObjectMapper().readValue(course, CourseModel.class);
		Course checkCourse = courseService.getByTitle(courseData.getTitle());

		if (checkCourse == null) {

			List<String> fileNames = new ArrayList<>();
			
			Arrays.asList(files).stream().forEach(file -> {
				uploadFile(file, courseData.getTitle());
				String extension = FilenameUtils.getExtension(file.getOriginalFilename());
				fileNames.add(courseData.getTitle() + name + "." + extension);
				++name;
			});
			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Added New Course " + courseData.getTitle());
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			courseData.setVideoUrl(fileNames.get(0));
			courseData.setThumbnail(fileNames.get(1));
			Course courseAdd = new Course(courseData);
			courseService.registerNewCourse(courseAdd);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	//// Update Course with one file
	@PutMapping({ "/updateCourseOne/{id}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> updateCourse(@RequestParam(name = "courseFile") MultipartFile file,
			@RequestParam(name = "course") String course, @RequestParam(name = "userName") String userName,
			@PathVariable("id") Long id) throws IOException, JsonProcessingException {

		CourseModel courseData = new ObjectMapper().readValue(course, CourseModel.class);
		Course checkCourse = courseService.getCoursesById(id);

		if (checkCourse != null) {
			
			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String filename = courseData.getTitle() + "." + extension;
			Path FileNameAndPath = Paths.get(uploadCourse+"/CourseFile", filename);

			try {

				Files.write(FileNameAndPath, file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Updated Course " + courseData.getTitle());
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			checkCourse.setThumbnail(filename);
			CourseCategory cat = new CourseCategory();
			cat.setId(courseData.getCategoryId());

			User trainer = new User();
			trainer.setUserName(courseData.getUserId());

			checkCourse.setCategory(cat);
			checkCourse.setCourseProviderOption(courseData.getCourseProviderOption());
			checkCourse.setDescription(courseData.getDescription());
			checkCourse.setTimelineInDays(courseData.getTimelineInDays());
			checkCourse.setVideoUrl(courseData.getVideoUrl());
			checkCourse.setLastModified(courseData.getLastModified());
			checkCourse.setLanguage(courseData.getLanguage());
			checkCourse.setShortDescription(courseData.getShortDescription());
			checkCourse.setPreCourse(courseData.getPreCourse());
			checkCourse.setLevel(courseData.getLevel());
			checkCourse.setTitle(courseData.getTitle());
			checkCourse.setOutcomes(courseData.getOutcomes());
			checkCourse.setRequirements(courseData.getRequirements());
			checkCourse.setUser(trainer);
			checkCourse.setGradingVisibility(courseData.getGradingVisibility());
			checkCourse.setMetaKeywords(courseData.getMetaKeywords());
			checkCourse.setIsFreeCourse(courseData.getIsFreeCourse());
			checkCourse.setTargetGroup(courseData.getTargetGroup());
			checkCourse.setStartDate(courseData.getStartDate());
			checkCourse.setEndDate(courseData.getEndDate());
			checkCourse.setVenue(courseData.getVenue());
			courseService.saveCourse(checkCourse);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	// Update Course with two files
	@PutMapping({ "/updateCourse/{id}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> updateCourses(@RequestParam(name = "courseFile") MultipartFile[] files,
			@RequestParam(name = "course") String course, @RequestParam(name = "userName") String userName,
			@PathVariable("id") Long id) throws IOException, JsonProcessingException {

		CourseModel courseData = new ObjectMapper().readValue(course, CourseModel.class);
		Course checkCourse = courseService.getCoursesById(id);

		if (checkCourse != null) {

			List<String> fileNames = new ArrayList<>();

			Arrays.asList(files).stream().forEach(file -> {
				uploadFile(file, courseData.getTitle());
				String extension = FilenameUtils.getExtension(file.getOriginalFilename());
				fileNames.add(courseData.getTitle() + name + "." + extension);
				++name;
			});
			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Updated Course " + courseData.getTitle());
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			checkCourse.setVideoUrl(fileNames.get(0));
			if (fileNames.size() > 1) {
				checkCourse.setThumbnail(fileNames.get(1));
			}
			CourseCategory cat = new CourseCategory();
			cat.setId(courseData.getCategoryId());
			checkCourse.setCategory(cat);

			User trainer = new User();
			trainer.setUserName(courseData.getUserId());
			checkCourse.setUser(trainer);

			checkCourse.setCourseProviderOption(courseData.getCourseProviderOption());
			checkCourse.setDescription(courseData.getDescription());
			checkCourse.setLastModified(courseData.getLastModified());
			checkCourse.setLanguage(courseData.getLanguage());
			checkCourse.setShortDescription(courseData.getShortDescription());
			checkCourse.setPreCourse(courseData.getPreCourse());
			checkCourse.setLevel(courseData.getLevel());
			checkCourse.setTitle(courseData.getTitle());
			checkCourse.setGradingVisibility(courseData.getGradingVisibility());
			checkCourse.setOutcomes(courseData.getOutcomes());
			checkCourse.setRequirements(courseData.getRequirements());
			checkCourse.setTimelineInDays(courseData.getTimelineInDays());
			checkCourse.setMetaKeywords(courseData.getMetaKeywords());
			checkCourse.setIsFreeCourse(courseData.getIsFreeCourse());
			checkCourse.setTargetGroup(courseData.getTargetGroup());
			checkCourse.setStartDate(courseData.getStartDate());
			checkCourse.setEndDate(courseData.getEndDate());
			checkCourse.setVenue(courseData.getVenue());
			courseService.saveCourse(checkCourse);
			return new ResponseEntity<>(HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}

	// Update Course with out file
	@PutMapping({ "/updateCoursedata/{id}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> updateCourses(@RequestParam(name = "course") String course,
			@RequestParam(name = "userName") String userName, @PathVariable("id") Long id)
			throws IOException, JsonProcessingException {

		CourseModel courseData = new ObjectMapper().readValue(course, CourseModel.class);
		Course checkCourse = courseService.getCoursesById(id);

		if (checkCourse != null) {

			checkCourse.setVideoUrl(courseData.getVideoUrl());
			CourseCategory cat = new CourseCategory();
			cat.setId(courseData.getCategoryId());
			checkCourse.setCategory(cat);

			User trainer = new User();
			trainer.setUserName(courseData.getUserId());
			checkCourse.setUser(trainer);

			checkCourse.setCourseProviderOption(courseData.getCourseProviderOption());
			checkCourse.setDescription(courseData.getDescription());
			checkCourse.setLastModified(courseData.getLastModified());
			checkCourse.setLanguage(courseData.getLanguage());
			checkCourse.setShortDescription(courseData.getShortDescription());
			checkCourse.setPreCourse(courseData.getPreCourse());
			checkCourse.setLevel(courseData.getLevel());
			checkCourse.setTitle(courseData.getTitle());
			checkCourse.setOutcomes(courseData.getOutcomes());
			checkCourse.setRequirements(courseData.getRequirements());
			checkCourse.setGradingVisibility(courseData.getGradingVisibility());
			checkCourse.setMetaKeywords(courseData.getMetaKeywords());
			checkCourse.setTimelineInDays(courseData.getTimelineInDays());
			checkCourse.setIsFreeCourse(courseData.getIsFreeCourse());
			checkCourse.setTargetGroup(courseData.getTargetGroup());
			checkCourse.setStartDate(courseData.getStartDate());
			checkCourse.setEndDate(courseData.getEndDate());
			checkCourse.setVenue(courseData.getVenue());
			courseService.saveCourse(checkCourse);
			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Updated Course " + courseData.getTitle());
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

	@GetMapping({ "/listCourses" })
	public List<CourseModel> getCourses() {
		return courseService.getCourses();
	}

	@GetMapping({ "/listActiveCourses" })
	public List<CourseModel> getActiveCourses() {
		return courseService.getActiveCourses();
	}

	@GetMapping({ "/getCourses/{userName}" })
	public List<CourseModel> getCoursesByUserId(@PathVariable("userName") String userId) {
		return courseService.getCoursesByUserId(userId);
	}

	@GetMapping({ "/selectCourseByCategory/{catId}" })
	public List<CourseModel> selectCourseByCategory(@PathVariable("catId") String catId) {
		return courseService.getCoursesByCategory(catId);
	}

	@GetMapping({ "/selectCourseByTrainer/{userId}" })
	public List<CourseModel> selectCourseByTrainer(@PathVariable("userId") String userId) {
		return courseService.selectCourseByTrainer(userId);
	}

	@GetMapping({ "/selectCourseByStatus/{status}" })
	public List<CourseModel> selectCourseByStatus(@PathVariable("status") String status) {
		return courseService.selectCourseByStatus(status);
	}

	@GetMapping({ "/getCourseBySearchKey/{searchKey}" })
	public List<CourseModel> getCourseBySearchKey(@PathVariable("searchKey") String searchKey) {
		return courseService.getCourseBySearchKey(searchKey);
	}

	// count all courses
	@GetMapping({ "/countcourses" })
	public Long countCourses() {
		return courseService.countCourse();
	}

	// count active courses
	@GetMapping({ "/countActiveCourses" })
	public Long countActiveCourses() {
		return courseService.countActive();
	}

	@GetMapping({ "/trainerByCourseCount" })
	public List<TrainerByCourseCount> trainerByCourseCount() {
		return courseService.trainerByCourseCount();
	}

	// count with out preeCourse courses
	@GetMapping({ "/countFreeCourses" })
	public Long countPreCourses() {
		return courseService.countFree();
	}

	@GetMapping({ "/countWithOutPreCourses/{trainerId}" })
	public Long countWithoutPreeCourse(@PathVariable(name = "trainerId") String trainerId) {
		return courseService.countWithoutPreeCourse(trainerId);
	}

	@GetMapping("/getCoursesById/{id}")
	public CourseModel getCoursesById(@PathVariable("id") Long id) {
		return courseService.getCoursesByIdone(id);

	}

	@GetMapping({ "/selectCourseByStatusandUserName/{status}/{userName}" })
	public List<CourseModel> selectCourseByStatusandUserName(@PathVariable(name = "status") String status,
			@PathVariable(name = "userName") String userName) {
		return courseService.selectCourseByStatusandUserName(status, userName);
	}

	@GetMapping({ "/courseByCategoryandUserName/{catid}/{userName}" })
	public List<CourseModel> courseByCategoryandUserName(@PathVariable(name = "catid") String catid,
			@PathVariable(name = "userName") String userName) {
		return courseService.courseByCategoryandUserName(catid, userName);
	}

	@DeleteMapping("/deleteCourse/{id}/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> deleteCourse(@PathVariable("id") Long id, @PathVariable("userName") String userName) {
		courseService.deleteCourse(id);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		UserLog userLog = new UserLog();
		userLog.setAction("Deleted Course");
		User user = new User();
		user.setUserName(userName);
		userLog.setUser(user);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/updateStatus/{id}/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public void updateStatus(@PathVariable("id") Long id, @RequestBody String status,
			@PathVariable("userName") String userName) {
		Course courseData = courseService.getCoursesById(id);
		courseData.setStatus(status);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		UserLog userLog = new UserLog();
		userLog.setAction("Made Course " + courseData.getTitle() + " " + status);
		User user = new User();
		user.setUserName(userName);
		userLog.setUser(user);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		courseService.saveCourse(courseData);
	}

}
