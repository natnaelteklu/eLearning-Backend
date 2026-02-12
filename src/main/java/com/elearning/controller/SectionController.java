package com.elearning.controller;

import java.text.SimpleDateFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import org.springframework.web.bind.annotation.RestController;

import com.elearning.dao.SectionDao.SectionCountByCourseId;
import com.elearning.entity.Course;
import com.elearning.entity.Section;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.SectionModel;
import com.elearning.service.CourseService;
import com.elearning.service.LessonService;
import com.elearning.service.SessionAndUserLogService;

@RestController
@CrossOrigin()
public class SectionController {

	@Autowired
	private LessonService lessonService;
	
	@Autowired
	private CourseService courseService;
	
	@Autowired
	private SessionAndUserLogService sessionService;

	@PostMapping("/addSection/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> addSection(@RequestBody SectionModel section,
			@PathVariable("userName") String userName) {
		Section sectionCheck = courseService.getByCourseId(section.getCourseId(), section.getTitle());
		Course checkCourse = courseService.getCoursesById(section.getCourseId());
		if (sectionCheck == null) {
			Section sectionAdd = new Section(section);
			courseService.addSection(sectionAdd);

			UserLog userLog = new UserLog();
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			userLog.setAction("Added New Section " + section.getTitle() + " For " + checkCourse.getTitle());
			User user = new User();
			user.setUserName(userName);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return new ResponseEntity<>(HttpStatus.OK);
		} else
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/getSectionById/{id}")
	public List<SectionModel> getSections(@PathVariable("id") Long id) {
		return lessonService.getSectionById(id);

	}

	@GetMapping("/getSectionCountByCourseId")
	public List<SectionCountByCourseId> getSectionCountByCourseId() {

		return lessonService.getSectionCountByCourseId();
	}

	@GetMapping("/getSectionEdit/{id}")
	public SectionModel getSectionEdit(@PathVariable("id") Long id) {
		return lessonService.getSectionEditFront(id);

	}

	@PutMapping("/updateSection/{id}/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public Section updateSection(@PathVariable("id") Long id, @PathVariable("userName") String userName,
			@RequestBody SectionModel section) {
		Section existingSection = lessonService.getSectionEdit(id);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		UserLog userLog = new UserLog();
		userLog.setAction("Renamed Section From " + existingSection.getTitle() + " to " + section.getTitle()+
				" on a course "+ existingSection.getCourse().getTitle());
		User user = new User();
		user.setUserName(userName);
		userLog.setUser(user);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		existingSection.setTitle(section.getTitle());
		lessonService.updateSection(existingSection);
		return lessonService.getSectionEdit(id);

	}

	@GetMapping("/getSections")
	public List<SectionModel> getSections() {
		return lessonService.getSections();

	}

	@DeleteMapping("/deleteSection/{id}/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public ResponseEntity<String> deleteSection(@PathVariable("id") Long id,
			@PathVariable("userName") String userName) {
		Section checkSection = lessonService.getSectionEdit(id);
		lessonService.deleteSection(id);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		UserLog userLog = new UserLog();

		userLog.setAction("Deleted Section " + checkSection.getTitle()+
				" on a course "+ checkSection.getCourse().getTitle());
		User user = new User();
		user.setUserName(userName);
		userLog.setUser(user);
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return new ResponseEntity<>(HttpStatus.OK);
	}
}
