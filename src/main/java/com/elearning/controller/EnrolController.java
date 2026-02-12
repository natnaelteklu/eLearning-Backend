package com.elearning.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.MessagingException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.dao.EnrolDao.EnrollByCourseCount;
import com.elearning.dao.EnrolDao.EnrollByProgress;
import com.elearning.dao.EnrolDao.EnrollByUserName;
import com.elearning.entity.Course;
import com.elearning.entity.Enrol;
import com.elearning.entity.Notification;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.exception.ExcelValidationException;
import com.elearning.model.EnrolModel;
import com.elearning.service.CourseService;
import com.elearning.service.EnrolService;
import com.elearning.service.SessionAndUserLogService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

@RestController
@CrossOrigin()
public class EnrolController {
	@Autowired
	private EnrolService enrolService;
	@Autowired
	private SessionAndUserLogService sessionService;

	@Autowired
	private CourseService courseService;

	@PostMapping("/enrollTrainee")
	public ResponseEntity<String> enrollTrainee(@RequestBody EnrolModel enrolData) {

		Course courseData = courseService.getCoursesById(enrolData.getCourseId());

		Enrol enrollData = enrolService.getEnrolled(enrolData.getUserId(), enrolData.getCourseId());
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		UserLog userLog = new UserLog();
		if (enrollData != null) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		if (courseData != null) {
			if (!courseData.getPreCourse().equalsIgnoreCase("None")) {
				Enrol preEnroll = enrolService.getEnrolled(enrolData.getUserId(),
						Integer.valueOf(courseData.getPreCourse()));
				if (preEnroll != null) {
					if (preEnroll.getProgress() == 100.00) {
						userLog.setAction(enrolData.getUserId() + " Enrolled For " + courseData.getTitle());
						User user = new User();
						user.setUserName(enrolData.getUserId());
						userLog.setUser(user);
						userLog.setDateTime(timeStamp);
						sessionService.addUserLog(userLog);

						Enrol enrol = new Enrol(enrolData);
						enrolService.enrolStudent(enrol, courseData);
						return new ResponseEntity<>(HttpStatus.OK);

					} else {
						return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
					}
				} else {
					return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
				}
			} else {
				userLog.setAction(enrolData.getUserId() + " Enrolled For " + courseData.getTitle());
				User user = new User();
				user.setUserName(enrolData.getUserId());
				userLog.setUser(user);
				userLog.setDateTime(timeStamp);

				sessionService.addUserLog(userLog);
				Enrol enrol = new Enrol(enrolData);
				enrolService.enrolStudent(enrol, courseData);
				return new ResponseEntity<>(HttpStatus.OK);
			}
		}
		return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}

	@DeleteMapping("/deleteFromEnroll/{id}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('USER')")
	public ResponseEntity<String> deleteFromEnroll(@PathVariable Long id) {
		enrolService.deleteFromEnroll(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/groupUnenroll/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> deleteFromEnroll(@PathVariable Long[] id) {
		for (int i = 0; i < id.length; i++) {
			enrolService.deleteFromEnroll(id[i]);
		}

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/getEnrolled/{userName}/{id}")
	public Enrol getEnrolled(@PathVariable("userName") String userId, @PathVariable("id") int id) {
		return enrolService.getEnrolled(userId, id);

	}

	@GetMapping("/getEnrollByTraineeIdandTrainerId/{trainerId}/{userId}")
	public List<EnrolModel> getEnrollByTraineeIdandTrainerId(@PathVariable(name = "trainerId") String trainerId,
			@PathVariable(name = "userId") String userId) {
		return enrolService.getEnrollByTraineeIdandTrainerId(trainerId, userId);

	}

	@PutMapping("/addQuizresult/{userName}/{id}")
	public Enrol addQuizresult(@PathVariable("userName") String userId, @PathVariable("id") int id,
			@RequestParam(name = "result") String result) {
		Enrol enrol = enrolService.getEnrolled(userId, id);
		if (enrol != null) {
			enrol.setResults(result);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			UserLog userLog = new UserLog();
			userLog.setAction("Has Taken Final Exam with " + result + " score");
			User user = new User();
			user.setUserName(userId);
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return enrolService.updateResult(enrol);
		}
		return null;
	}

	@GetMapping("/getEnrolledData")
	public List<EnrolModel> getEnrolledData() {
		return enrolService.getEnrolledData();

	}

	@GetMapping("/getEnrollByTrainerId/{trainerId}")
	public List<EnrolModel> getEnrollByTrainerId(@PathVariable(name = "trainerId") String trainerId) {
		return enrolService.getEnrollByTrainerId(trainerId);

	}

	@GetMapping("/getEnrolledUsersByCourseId/{courseId}")
	public List<EnrolModel> getEnrolledUsersByCourseId(@PathVariable(name = "courseId") int courseId) {
		return enrolService.getEnrolledUsersByCourseId(courseId);

	}

	@GetMapping("/countEnrollProgressByTrianerId/{trainerId}")
	public List<EnrollByProgress> countEnrollProgressByTrianerId(@PathVariable(name = "trainerId") String trainerId) {
		return enrolService.countEnrollProgressByTrianerId(trainerId);

	}

	@GetMapping("/countEnrollbyCid")
	public List<EnrollByCourseCount> countEnrollbyCid() {
		return enrolService.getCountEnrollByCid();

	}

	@GetMapping("/countEnrollByUser")
	public List<EnrollByUserName> countEnrollByUser() {
		return enrolService.countEnrollByUser();

	}

	@GetMapping("/countEnrollByProgress")
	public List<EnrollByProgress> countEnrollByProgress() {
		return enrolService.countEnrollByProgress();
	}

	@PutMapping("/addCompletedLesson/{id}/{userName}")
	@PreAuthorize("hasRole('USER')")
	public Enrol addCompletedLesson(@PathVariable("id") Long id, @PathVariable("userName") String userName,
			@RequestParam(name = "completedLessons") String completedLessons,
			@RequestParam(name = "progress") String progress) throws JsonMappingException, JsonProcessingException {
		return enrolService.addCompleteLesson(id, userName, completedLessons, progress);

	}

	// enroll filtering controller
	@GetMapping("/getEnrollByTraineeId/{traineeId}")
	public List<EnrolModel> getEnrollByTraineeId(@PathVariable(name = "traineeId") String traineeId) {
		return enrolService.getEnrollByUserId(traineeId);

	}

	@GetMapping("/getEnrollForCurrentUser")
	public List<EnrolModel> getEnrollForCurrentUser() {
		return enrolService.getEnrollForCurrentUser();
	}

	@GetMapping("/extendEnrolmentExpirationDate/{enorlId}/{numberOfDays}")
	public ResponseEntity<String> extendEnrolmentExpirationDate(@PathVariable(name = "enorlId") long enorlId,
			@PathVariable(name = "numberOfDays") long numberOfDays) {
		return enrolService.extendEnrolmentExpirationDate(enorlId, numberOfDays);
	}

	@GetMapping({ "/getEnrollByDateRange/{date}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public List<EnrolModel> getSessionByDateRange(@PathVariable(name = "date") String date) {
		return enrolService.getEnrolByDateRange(date);
	}

	@GetMapping({ "/getEnrollByDate/{date}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public List<EnrolModel> getSessionByDate(@PathVariable(name = "date") String date) {
		return enrolService.getEnrolByDate(date);
	}

	@GetMapping({ "/getEnrolByTrainerAndDateRange/{userName}/{date}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public List<EnrolModel> getEnrolByTrainerAndDateRange(@PathVariable(name = "userName") String userName,
			@PathVariable(name = "date") String date) {
		return enrolService.getEnrolByTrainerAndDateRange(userName, date);
	}

	@GetMapping({ "/getEnrolByTrainerandDate/{userName}/{date}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public List<EnrolModel> getEnrolByTrainerandDate(@PathVariable(name = "userName") String userName,
			@PathVariable(name = "date") String date) {
		return enrolService.getEnrolByTrainerandDate(userName, date);
	}

	@GetMapping({ "/getEnrolBetweenDate/{startDate}/{endDate}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public List<EnrolModel> getEnrolBetweenDate(@PathVariable(name = "startDate") String startDate,
			@PathVariable(name = "endDate") String endDate) {
		return enrolService.getEnrolBetweenDate(startDate, endDate);
	}

	@GetMapping({ "/getEnrolBetweenDateAndTrainer/{startDate}/{endDate}/{trainerId}" })
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	public List<EnrolModel> getEnrolBetweenDateAndTrainer(@PathVariable(name = "startDate") String startDate,
			@PathVariable(name = "endDate") String endDate, @PathVariable(name = "trainerId") String trainerId) {
		return enrolService.getEnrolBetweenDateAndTrainer(startDate, endDate, trainerId);
	}

	// multiple user enroll
	@PostMapping({ "/enrolMultiTrainee" })
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> enrolMultiTrainee(@RequestBody List<EnrolModel> enrolDatas) {
		enrolService.enrolMultiTrainee(enrolDatas);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/getEnrolledUsersByCourseIdandProgress/{courseId}")
	public List<EnrolModel> findUsersByCourseIdAndProgress(@PathVariable(name = "courseId") int courseId) {
		return enrolService.findUsersByCourseIdAndProgress(courseId);
	}

	@PutMapping("/resendForExam/{id}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('USER')")
	public ResponseEntity<String> resendForExam(@PathVariable Long id) {
		enrolService.resendForExam(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PostMapping("/enrolExcelUserList/{courseId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> mapReapExcelDatatoDB(@RequestParam("file") MultipartFile reapExcelDataFile,
			@PathVariable Long courseId) throws IOException, MessagingException, InterruptedException {

		XSSFWorkbook workbook = new XSSFWorkbook(reapExcelDataFile.getInputStream());
		XSSFSheet worksheet = workbook.getSheetAt(0);
		String regex = "^(.+)@(hibretbank)(.com)(.et)$";
		Pattern pattern = Pattern.compile(regex);

		Set<String> seenEmails = new HashSet<>();
		for (int i = 1; i <= worksheet.getLastRowNum(); i++) {
			XSSFRow row = worksheet.getRow(i);
			if (row == null || row.getCell(0) == null)
				continue;
			String email = row.getCell(0).toString().trim().toLowerCase();
			if (seenEmails.contains(email)) {
				workbook.close();
				throw new ExcelValidationException("Duplicate email found at row " + (i + 1) + ", column 1");
			}
			seenEmails.add(email);
		}

		Course course = courseService.getCoursesById(courseId);
		if (course == null) {
			workbook.close();
			throw new ExcelValidationException("Course Not Found with ID " + courseId);
		}

		String preCourseValue = course.getPreCourse();
		Long preCourseId = null;
		if (preCourseValue != null && !"None".equalsIgnoreCase(preCourseValue.trim())) {
			try {
				preCourseId = Long.valueOf(preCourseValue);
			} catch (NumberFormatException e) {
			}
		}

		List<EnrolModel> enrols = new ArrayList<>();
		List<Notification> notifications = new ArrayList<>();
		// Check if the email is outlook email else return error
		for (int i = 1; i <= worksheet.getLastRowNum(); i++) {
			XSSFRow row = worksheet.getRow(i);
			XSSFCell cell0 = row.getCell(0);

			String email = (cell0 != null) ? cell0.toString().trim().toLowerCase() : "";

			if (email == null || email.isEmpty()) {
				workbook.close();
				throw new ExcelValidationException("Empty Email at row " + (i + 1) + ", column 2");
			}

			Matcher matcher = pattern.matcher(email);

			if (!matcher.matches()) {
				Notification notify = new Notification();
				notify.setContent("Invalid email format at row " + (i + 1) + ", column 1: " + email);
				notifications.add(notify);
				continue;
				// throw new ExcelValidationException();
			}

			if (preCourseId != null && preCourseId != 0) {
				Enrol enrolment = enrolService.getEnrolled(email, preCourseId);

				if (enrolment == null) {
					Notification notify = new Notification();
					notify.setContent("User with email at row " + (i + 1) + ", column 1: " + email
							+ " not enrolled for precourse required by course!");
					notifications.add(notify);
					continue;
				}

				if (enrolment.getProgress() != 100.0) {
					Notification notify = new Notification();
					notify.setContent("User with email at row " + (i + 1) + ", column 1: " + email
							+ " not completed precourse required by course!");
					notifications.add(notify);
					continue;
				}
			}

			EnrolModel enrol = new EnrolModel();
			enrol.setCourseId(courseId);
			enrol.setUserId(email);
			enrol.setProgress(0.0);
			enrol.setTrainerId(course.getUser().getUserName());
			enrols.add(enrol);

		}

		// empID, username, password
		enrolService.enrolMultiTrainee(enrols, notifications);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/extendCourseExpiryDate/{courseId}/{extendDays}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> extendCourseExpiryDate(@PathVariable(name = "courseId") Long courseId,
			@PathVariable(name = "extendDays") int extendDays) {
		enrolService.extendCourseExpiryDate(courseId, extendDays);
		return new ResponseEntity<>(HttpStatus.OK);
	}
}
