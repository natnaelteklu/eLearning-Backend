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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.dao.LessonDao.LessonByCourseCount;
import com.elearning.entity.Lesson;
import com.elearning.entity.Section;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.LessonModel;
import com.elearning.service.LessonService;
import com.elearning.service.SessionAndUserLogService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import net.bytebuddy.utility.RandomString;

@RestController
@CrossOrigin()
public class LessonController {
	@Autowired
	private LessonService lessonService;
	@Autowired
	private SessionAndUserLogService sessionService;

	@Value("${app.upload-path}")
	public String uploadCourse;
	
	int name = 0;
	int names = 0;

	// LESSON WITH ONE FILE
	@PostMapping({ "/addLessonWithFile" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> addLesson(@RequestParam(name = "lessonFile") MultipartFile file,
			@RequestParam(name = "lesson") String lesson, @RequestParam(name = "userName") String userName)
			throws IOException, JsonProcessingException {

		LessonModel lessonData = new ObjectMapper().readValue(lesson, LessonModel.class);
		Lesson checkLesson = lessonService.getByTitle(lessonData.getLessonTitle(), lessonData.getSectionId());

		if (checkLesson == null) {

			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String filename = lessonData.getLessonTitle() + RandomString.make(5) + "." + extension;
			Lesson checkFile = lessonService.getByAttachment(filename);

			while (checkFile != null) {
				filename = lessonData.getLessonTitle() + RandomString.make(5) + "." + extension;
				checkFile = lessonService.getByAttachment(filename);

			}

			Path FileNameAndPath = Paths.get(uploadCourse+"/CourseFile", filename);

			try {

				Files.write(FileNameAndPath, file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			lessonData.setAttachment(filename);
			Lesson lessonAdd = new Lesson(lessonData);
			lessonService.addLesson(lessonAdd);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

			UserLog userLog = new UserLog();
			userLog.setAction("Added New Lesson " + lessonData.getLessonTitle()+
					" on a course "+ lessonAdd.getCourse().getTitle());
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

	@PutMapping("/updateLessonWithFile/{id}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> updateSection(@PathVariable("id") Long id,
			@RequestParam(name = "lessonFile") MultipartFile file, @RequestParam(name = "lesson") String lesson,
			@RequestParam(name = "userName") String userName) throws JsonMappingException, JsonProcessingException {
		LessonModel lessonData = new ObjectMapper().readValue(lesson, LessonModel.class);
		Lesson exisitingLesson = lessonService.getQuizEdit(id);

		if (exisitingLesson != null) {
			String extension = FilenameUtils.getExtension(file.getOriginalFilename());
			String filename = lessonData.getLessonTitle() + RandomString.make(5) + "." + extension;
			Lesson checkFile = lessonService.getByAttachment(filename);

			while (checkFile != null) {
				filename = lessonData.getLessonTitle() + RandomString.make(5) + "." + extension;
				checkFile = lessonService.getByAttachment(filename);
			}

			Path FileNameAndPath = Paths.get(uploadCourse+"/CourseFile", filename);

			try {

				Files.write(FileNameAndPath, file.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}

			exisitingLesson.setLessonTitle(lessonData.getLessonTitle());
			Section sec = new Section();
			sec.setId(lessonData.getSectionId());
			exisitingLesson.setSection(sec);
			exisitingLesson.setSummary(lessonData.getSummary());
			exisitingLesson.setAttachment(filename);
			exisitingLesson.setVideoType(lessonData.getVideoType());
			exisitingLesson.setLessonType(lessonData.getLessonType());
			exisitingLesson.setVideoUrl(lessonData.getVideoUrl());
			lessonService.updateQuiz(exisitingLesson);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

			UserLog userLog = new UserLog();
			userLog.setAction("Update Lesson " + lessonData.getLessonTitle()+
					" on a course "+ exisitingLesson.getCourse().getTitle());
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

	@PutMapping("/updateLessonwithoutFile/{id}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public Lesson updateLessonwithoutFile(@PathVariable("id") Long id, @RequestParam(name = "lesson") String lesson,
			@RequestParam(name = "userName") String userName) throws JsonMappingException, JsonProcessingException {
		LessonModel lessonData = new ObjectMapper().readValue(lesson, LessonModel.class);
		Lesson exisitingLesson = lessonService.getQuizEdit(id);
		exisitingLesson.setLessonTitle(lessonData.getLessonTitle());
		Section sec = new Section();
		sec.setId(lessonData.getSectionId());
		exisitingLesson.setSection(sec);
		exisitingLesson.setSummary(lessonData.getSummary());
		exisitingLesson.setAttachment(lessonData.getAttachment());
		exisitingLesson.setVideoType(lessonData.getVideoType());
		exisitingLesson.setLessonType(lessonData.getLessonType());
		exisitingLesson.setVideoUrl(lessonData.getVideoUrl());
		lessonService.updateQuiz(exisitingLesson);

		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		UserLog userLog = new UserLog();
		userLog.setAction("Updated Lesson " + exisitingLesson.getLessonTitle()+
				" on a course "+ exisitingLesson.getCourse().getTitle());
		User user = new User();
		user.setUserName(userName);
		userLog.setUser(user);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return lessonService.getQuizEdit(id);

	}

	@PostMapping("/addLesson/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> addLesson(@RequestBody LessonModel lesson,
			@PathVariable("userName") String userName) {
		Lesson checkLesson = lessonService.getByTitle(lesson.getLessonTitle(), lesson.getSectionId());
		String lessonType = "";
		if (lesson.getLessonType() != null) {
			lessonType = lesson.getLessonType();
		}
		if (checkLesson == null) {
			if (lessonType.equalsIgnoreCase("feedback")) {
				Lesson checkFeedback = lessonService.getByLessonTypeandCId(lesson.getLessonType(),
						lesson.getCourseId());
				if (checkFeedback == null) {
					Lesson lessonAdd = new Lesson(lesson);
					lessonService.addLesson(lessonAdd);
					String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

					UserLog userLog = new UserLog();
					userLog.setAction("Added New " + lessonType + " Named " + lesson.getLessonTitle()+
							" on a course "+ lessonAdd.getCourse().getTitle());
					User user = new User();
					user.setUserName(userName);
					userLog.setUser(user);
					userLog.setDateTime(timeStamp);
					sessionService.addUserLog(userLog);
					return new ResponseEntity<>(HttpStatus.OK);
				}
			} else if (lessonType.equalsIgnoreCase("quiz")) {
				Lesson lessonAdd = new Lesson(lesson);
				lessonService.addLesson(lessonAdd);
				String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

				UserLog userLog = new UserLog();
				userLog.setAction("Added New " + lessonType + " " + lesson.getLessonTitle()+
						" on a course "+ lessonAdd.getCourse().getTitle());
				User user = new User();
				user.setUserName(userName);
				userLog.setUser(user);
				userLog.setDateTime(timeStamp);
				sessionService.addUserLog(userLog);
				return new ResponseEntity<>(HttpStatus.OK);
			} else if (!lessonType.equalsIgnoreCase("quiz")) {
				Lesson lessonAdd = new Lesson(lesson);
				lessonService.addLesson(lessonAdd);
				String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

				UserLog userLog = new UserLog();
				userLog.setAction("Added New Youtube Lesson " + lesson.getLessonTitle()+
						" on a course "+ lessonAdd.getCourse().getTitle());
				User user = new User();
				user.setUserName(userName);
				userLog.setUser(user);
				userLog.setDateTime(timeStamp);
				sessionService.addUserLog(userLog);
				return new ResponseEntity<>(HttpStatus.OK);
			}
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		} else
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/getLessons")
	public List<LessonModel> getLessons() {
		return lessonService.getLessons();

	}

	@GetMapping("/getLessonCountByCourseId")
	public List<LessonByCourseCount> getCountByCourseId() {

		return lessonService.getCountByCourseId();
	}

	@GetMapping("/getLessonsbySectionId/{id}")
	public List<LessonModel> getLessonsbySectionId(@PathVariable("id") Long id) {
		return lessonService.getLessonsbySectionId(id);

	}

	@GetMapping("/getLessonsbyCid/{id}")
	public List<LessonModel> getLessonsbyCid(@PathVariable("id") Long id) {
		return lessonService.getLessonsbyCid(id);

	}
	
	@GetMapping("/getLessonsbyType/{type}")
	public List<LessonModel> getLessonsbyType(@PathVariable String type) {
		return lessonService.getLessonsbyType(type);

	}
	
	

	@GetMapping("/getLessonsbyId/{id}")
	public LessonModel getLessonsbyId(@PathVariable("id") Long id) {
		return lessonService.getLessonsbyId(id);

	}

	@PutMapping("/updateQuiz/{id}/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public Lesson updateSection(@PathVariable("id") Long id, @PathVariable("userName") String userName,
			@RequestBody LessonModel quiz) {
		Lesson exisitingQuiz = lessonService.getQuizEdit(id);
		exisitingQuiz.setLessonTitle(quiz.getLessonTitle());
		Section sec = new Section();
		sec.setId(quiz.getSectionId());
		exisitingQuiz.setSection(sec);
		exisitingQuiz.setSummary(quiz.getSummary());
		lessonService.updateQuiz(exisitingQuiz);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		UserLog userLog = new UserLog();
		userLog.setAction("Renamed Exam from " + exisitingQuiz.getLessonTitle() + " to " + quiz.getLessonTitle());
		User user = new User();
		user.setUserName(userName);
		userLog.setUser(user);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return lessonService.getQuizEdit(id);

	}

	@DeleteMapping("/deleteLesson/{id}/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> deleteLesson(@PathVariable("id") Long id, @PathVariable("userName") String userName) {
		Lesson exisiting = lessonService.getQuizEdit(id);
		lessonService.deleteLesson(id);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		UserLog userLog = new UserLog();
		userLog.setAction("Deleted Lesson " + exisiting.getLessonTitle());
		User user = new User();
		user.setUserName(userName);
		userLog.setUser(user);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return new ResponseEntity<>(HttpStatus.OK);
	}
}
