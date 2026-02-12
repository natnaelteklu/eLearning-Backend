package com.elearning.service;

import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

import javax.mail.MessagingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.elearning.dao.CourseDao;
import com.elearning.dao.EnrolDao;
import com.elearning.dao.EnrolDao.EnrollByCourseCount;
import com.elearning.dao.EnrolDao.EnrollByProgress;
import com.elearning.dao.EnrolDao.EnrollByUserName;
import com.elearning.dao.ExamResultDao;
import com.elearning.dao.LessonDao;
import com.elearning.entity.Certificate;
import com.elearning.entity.Course;
import com.elearning.entity.Enrol;
import com.elearning.entity.ExamResult;
import com.elearning.entity.Lesson;
import com.elearning.entity.Notification;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.EnrolModel;
import com.elearning.model.ExamResultModel;
import com.elearning.model.SecurityUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import net.bytebuddy.utility.RandomString;

@Service
public class EnrolService {
	@Autowired
	private EnrolDao enrolDao;

	@Autowired
	private CourseDao courseDao;
	@Autowired
	private LessonDao lessonDao;
	@Autowired
	ExamResultDao examResultDao;
	@Autowired
	private MailService mailService;

	@Autowired
	private LessonService lessonService;

	@Autowired
	private CertificateService certificateService;

	@Autowired
	private ExamResultService examService;

	@Autowired
	private UserService userService;

	@Autowired
	private SessionAndUserLogService sessionService;

	public static String getExpirationDate(long workingDays) {
		LocalDate date = LocalDate.now();
		int addedDays = 0;

		while (addedDays < workingDays) {
			date = date.plusDays(1);
			DayOfWeek dayOfWeek = date.getDayOfWeek();
			if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
				addedDays++;
			}
		}

		return date.format(DateTimeFormatter.ISO_LOCAL_DATE);
	}

	public Enrol enrolStudent(Enrol enrolData, Course course) {
		String expirationDate = getExpirationDate(course.getTimelineInDays());
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
		enrolData.setDateAdded(timeStamp);
		enrolData.setExpirationDate(expirationDate);
		enrolData.setStatus("Active");
		enrolData.setProgress(0.00);
		return enrolDao.save(enrolData);
	}

	public Enrol getEnrolled(String userId, long id) {
		return enrolDao.getEnrollByuserIdandcourseId(userId, id);
	}

	public List<EnrolModel> getEnrolledData() {
		List<Enrol> enorlls = enrolDao.getEnrolledData();
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrollByCourseCount> getCountEnrollByCid() {
		return enrolDao.countEnrollByCid();
	}

	public Enrol addCompleteLesson(Long courseId, String userName, String completedLessons, String progress)
			throws JsonMappingException, JsonProcessingException {

		Enrol enrol = enrolDao.getEnrollByuserIdandcourseId(userName, courseId);
		if (enrol == null)
			return null;

		Course course = courseDao.findById(courseId).orElse(null);
		if (course == null || course.getLessons().isEmpty())
			throw new IllegalStateException("Course or lessons not found");

		ObjectMapper objectMapper = new ObjectMapper();

		// Handle null or empty inputs safely
		String incomingJson = completedLessons != null ? completedLessons : "[]";
		String existingJson = enrol.getCompletedLessons() != null ? enrol.getCompletedLessons() : "[]";

		Set<String> incomingLessons = new HashSet<>(
				objectMapper.readValue(incomingJson, new TypeReference<List<String>>() {
				}));
		Set<String> existingLessons = new HashSet<>(
				objectMapper.readValue(existingJson, new TypeReference<List<String>>() {
				}));

		if (existingLessons.containsAll(incomingLessons)) {
			return enrol; // No new lesson completed
		}

		// Update completed lessons and progress
		int totalLessons = course.getLessons().size();
		double progressIncrement = 100.0 / totalLessons;
		double newProgress = (existingLessons.size() * progressIncrement) + progressIncrement;
		if (newProgress > 99)
			newProgress = 100.0;
		newProgress = Math.min(newProgress, 100.0);
		enrol.setProgress(newProgress);
		enrol.setCompletedLessons(completedLessons);

		// Logging
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a").format(new Date());
		UserLog log = new UserLog();
		String shortProgress = progress.length() > 3 ? progress.substring(0, 2) : progress;
		log.setAction("Has Finshed one Lesson Progress " + shortProgress + "%");
		log.setDateTime(timeStamp);
		log.setUser(new User(userName));
		sessionService.addUserLog(log);

		int average = 0;
		int result = 0;
		int noOfquestion = 0;
		if (newProgress >= 100.0) {
			String unqueId = RandomString.make(12);
			Certificate certify = certificateService.getByCertificateId(unqueId);
			while (certify != null) {
				unqueId = RandomString.make(12);
				certify = certificateService.getByCertificateId(unqueId);
			}

			if (course != null && certify == null) {
				List<ExamResult> examResult = examService.findByCourseIdandUsername(course.getId(), userName);
				List<ExamResultModel> examModels = new ArrayList<>();
				for (ExamResult examone : examResult) {
					ExamResultModel model = new ExamResultModel(examone);
					examModels.add(model);
				}

				for (ExamResultModel exam : examModels) {
					Lesson lesson = lessonService.getLessonsbyIdEnroll(exam.getExamId());
					if (lesson != null) {
						if (lesson.getLessonType().equals("pre-exam")) {
							continue;
						}

						result = result + Integer.valueOf(exam.getResult());
						noOfquestion = noOfquestion + Integer.valueOf(exam.getTotalQuestions());
					}
				}
				if (noOfquestion != 0) {
					average = result * 100;
					average = average / noOfquestion;
				}

				if (average >= 50 && "Visible".equals(course.getGradingVisibility())) {
					String grade = calculateGrade(average);
					String dateofComplation = new SimpleDateFormat("yyyy/MM/dd").format(new java.util.Date());
					Certificate certificate = new Certificate();
					certificate.setComplationDate(dateofComplation);
					User userd = new User();
					userd.setUserName(userName);
					certificate.setUser(userd);
					certificate.setGrade(grade);
					certificate.setTitle(course.getTitle());
					certificate.setCertificateId(unqueId.toUpperCase());
					certificateService.addCertificate(certificate);

				}

			}
			if (noOfquestion != 0 && "Visible".equals(course.getGradingVisibility())) {
				enrol.setResults(average >= 50 ? "Passed" : "Failed");
				enrol.setScore(result + "/" + noOfquestion);
			} else if (noOfquestion != 0 && "Hidden".equals(course.getGradingVisibility())) {
				enrol.setResults(null);
				enrol.setScore(result + "/" + noOfquestion);
				System.out.println("Score" + result + "number of question" + noOfquestion);
			} else {
				enrol.setResults("Not Evaluated");
			}
			enrol.setCompleteDate(timeStamp);
		}

		return enrolDao.save(enrol);
	}

	private String calculateGrade(int average) {
		if (average >= 90)
			return "A+";
		if (average >= 85)
			return "A";
		if (average >= 80)
			return "A-";
		if (average >= 75)
			return "B+";
		if (average >= 70)
			return "B";
		if (average >= 65)
			return "B-";
		if (average >= 60)
			return "C+";
		if (average >= 55)
			return "C";
		return "D";
	}

	public Enrol updateResult(Enrol enrol) {
		return enrolDao.save(enrol);
	}

	public void deleteFromEnroll(Long id) {
		enrolDao.deleteById(id);
	}

	public void resendForExam(Long id) {
		Enrol enrol = enrolDao.findById(id).orElse(null);
		if (enrol != null) {
			try {
				ObjectMapper objectMapper = new ObjectMapper();

				// Get quiz lesson IDs
				List<Long> quizeLessons = lessonDao.findByLessonTypeAndCourseId("quiz", enrol.getCourse().getId());

				// Convert completed lessons from JSON string to List<String>
				String completedLessonsStr = enrol.getCompletedLessons();
				List<String> completedLessons = objectMapper.readValue(completedLessonsStr,
						new TypeReference<List<String>>() {
						});

				// Convert quizeLessons (List<Long>) to List<String>
				List<String> quizeLessonsAsString = quizeLessons.stream().map(String::valueOf).map(String::trim) // Trim
																													// spaces
						.collect(Collectors.toList());

				// Trim spaces from completed lessons
				completedLessons = completedLessons.stream().map(String::trim).collect(Collectors.toList());

				// Remove quiz lessons from completed lessons
				List<String> updatedCompletedLessons = completedLessons.stream()
						.filter(lesson -> !quizeLessonsAsString.contains(lesson)).collect(Collectors.toList());

				int totalLessons = enrol.getCourse().getLessons().size();

				// Calculate Progress (Avoid Division by Zero)
				double eachPercentage = (completedLessons.size() > 0) ? (100.0 / totalLessons) : 0;
				double removedLessons = eachPercentage * quizeLessons.size(); // Avoid
				// 100%
				double remainingPercentage = 100 - removedLessons;
				String timeStamp = new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());

				// Update Enrol object
				enrol.setStatus("Active");
				enrol.setResults(null);
				enrol.setScore(null);
				enrol.setCompleteDate(null);
				enrol.setProgress(remainingPercentage);
				enrol.setLastModified(timeStamp);
				enrol.setResendCount(enrol.getResendCount() + 1);

				for (long quizId : quizeLessons) {

					ExamResult result = examResultDao.findByExamIdandUserId(quizId, enrol.getUser().getUserName());
					result.setAllowedAttempts(result.getAllowedAttempts() + 1);
					examResultDao.save(result);
				}

				String updatedCompletedLessonsStr = objectMapper.writeValueAsString(updatedCompletedLessons);
				enrol.setCompletedLessons(updatedCompletedLessonsStr);

				long numberOfDays = enrol.getCourse().getTimelineInDays();
				enrol.setExpirationDate(getExpirationDate(numberOfDays));

				enrolDao.save(enrol);
				mailService.sendReExamInvitaionEmail(enrol.getUser(), enrol);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public List<EnrollByUserName> countEnrollByUser() {
		return enrolDao.countEnrollByUser();
	}

	public List<EnrollByProgress> countEnrollByProgress() {
		return enrolDao.countEnrollByProgress();
	}

	public List<EnrolModel> getEnrollByTrainerId(String trainerId) {

		List<Enrol> enorlls = enrolDao.findBytrainerId(trainerId);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrollByProgress> countEnrollProgressByTrianerId(String trainerId) {
		return enrolDao.countEnrollProgressByTrianerId(trainerId);
	}

	public List<EnrolModel> getEnrolByTrainerandDate(String userName, String date) {

		List<Enrol> enorlls = enrolDao.getEnrolByTrainerandDate(userName, date);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrolModel> getEnrolByTrainerAndDateRange(String userName, String date) {
		List<Enrol> enorlls = enrolDao.getEnrolByTrainerAndDateRange(userName, date);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrolModel> getEnrollByUserId(String traineeId) {
		List<Enrol> enorlls = enrolDao.findByuser_UserName(traineeId);
		return enorlls.stream().map(EnrolModel::new).toList();

	}

	public List<EnrolModel> getEnrollForCurrentUser() {
		List<Enrol> enorlls = enrolDao.findByuser_UserName(SecurityUtils.getCurrentUsername());
		return enorlls.stream().map(EnrolModel::new).toList();

	}

	public List<EnrolModel> getEnrolByDateRange(String date) {

		List<Enrol> enorlls = enrolDao.getByRange(date);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrolModel> getEnrolByDate(String date) {
		List<Enrol> enorlls = enrolDao.getByDateAdded(date);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrolModel> getEnrolBetweenDate(String startDate, String endDate) {
		List<Enrol> enorlls = enrolDao.getBetweenDateRange(startDate, endDate);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrolModel> getEnrolBetweenDateAndTrainer(String startDate, String endDate, String trainerId) {
		List<Enrol> enorlls = enrolDao.getBetweenDateRangeAndTrainer(startDate, endDate, trainerId);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public void enrolMultiTrainee(List<EnrolModel> enrolDatas) {
		String dateAdded = new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
		Course course = courseDao.findById(enrolDatas.get(0).getCourseId()).orElse(null);
		String expirationDate = getExpirationDate(course.getTimelineInDays());

		List<Enrol> enrolls = new ArrayList<>();

		for (EnrolModel model : enrolDatas) {
			boolean existingEnrol = enrolDao.existsByUser_UserNameAndCourse_Id(model.getUserId(), model.getCourseId());
			if (existingEnrol) {
				continue;
			}
			Enrol enroll = new Enrol(model);
			enroll.setDateAdded(dateAdded);
			enroll.setExpirationDate(expirationDate);
			enroll.setStatus("Active");
			enroll.setProgress(0.00);

			try {
				enrolDao.save(enroll);
			} catch (Exception e) {
			}

			enrolls.add(enroll);
		}

		if (!enrolls.isEmpty()) {

			Executor executor = Executors.newSingleThreadExecutor();
			executor.execute(() -> {
				try {
					mailService.sendTrainingInvitationEmail(enrolls, course, expirationDate);
				} catch (Exception e) {
					e.printStackTrace();
				}
			});
		}
	}

	public void enrolMultiTrainee(List<EnrolModel> enrolDatas, List<Notification> notifications) {
		String dateAdded = new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
		Course course = courseDao.findById(enrolDatas.get(0).getCourseId()).orElse(null);

		if (course == null) {
			Notification notify = new Notification();
			notify.setContent("Course not found for ID " + enrolDatas.get(0).getCourseId());
			notifications.add(notify);
			return;
		}

		String expirationDate = getExpirationDate(course.getTimelineInDays());
		List<Enrol> enrolls = new ArrayList<>();

		for (int i = 0; i < enrolDatas.size(); i++) {
			EnrolModel model = enrolDatas.get(i);
			User user = userService.getByusername(model.getUserId());

			if (user == null) {
				Notification notify = new Notification();
				notify.setContent("User not found by username " + model.getUserId() + " at row " + (i + 2));
				notifications.add(notify);
				continue;
			}

			// Validate if user has role "USER"
			boolean hasTraineeRole = user.getRole().stream()
					.anyMatch(role -> "USER".equalsIgnoreCase(role.getRoleName()));

			boolean existingEnrol = enrolDao.existsByUser_UserNameAndCourse_Id(model.getUserId(), model.getCourseId());

			if (!hasTraineeRole) {
				Notification notify = new Notification();
				notify.setContent("User does not have trainee role: " + model.getUserId() + " at row " + (i + 2));
				notifications.add(notify);
			} else if (existingEnrol) {
				Notification notify = new Notification();
				notify.setContent("User already enrolled: " + model.getUserId() + " at row " + (i + 2));
				notifications.add(notify);
			} else {
				Enrol newEnrol = new Enrol(model);
				newEnrol.setDateAdded(dateAdded);
				newEnrol.setExpirationDate(expirationDate);
				newEnrol.setStatus("Active");
				newEnrol.setProgress(0.00);
				try {
					enrolDao.save(newEnrol);
				} catch (Exception e) {
				}
				enrolls.add(newEnrol);
			}
		}

		if (!enrolls.isEmpty()) {
			Executor executor = Executors.newSingleThreadExecutor();
			executor.execute(() -> {
				try {
					mailService.sendTrainingInvitationEmail(enrolls, course, expirationDate);
				} catch (Exception e) {
					e.printStackTrace();
				}
			});
		}
		int maxRetry = 5;
		int retryCount = 0;
		while (retryCount < maxRetry) {
			try {
				String currentUser = SecurityUtils.getCurrentUsername();
				mailService.sendEnrollmentSummaryEmail(currentUser, notifications);
				break;
			} catch (Exception e) {
				retryCount++;
			}
		}
	}

	public List<Enrol> getEnrollByCourseId(long courseId) {
		List<Enrol> enrols = enrolDao.findBycourseId(courseId);

		return enrols;
	}

	public List<EnrolModel> getEnrollByTraineeIdandTrainerId(String trainerId, String userId) {

		List<Enrol> enorlls = enrolDao.getByUserIdAndTrainerId(userId, trainerId);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrolModel> getEnrolledUsersByCourseId(int courseId) {

		List<Enrol> enorlls = enrolDao.findBycourseId(courseId);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public List<EnrolModel> findUsersByCourseIdAndProgress(int courseId) {
		List<Enrol> enorlls = enrolDao.findUsersByCourseIdAndProgress(courseId);
		return enorlls.stream().map(EnrolModel::new).toList();
	}

	public ResponseEntity<String> extendEnrolmentExpirationDate(long enorlId, long numberOfDays) {
		Enrol enrol = enrolDao.findById(enorlId).orElse(null);
		enrol.setExpirationDate(getExpirationDate(numberOfDays));
		enrol.setStatus("Active");
		enrolDao.save(enrol);

		Executor executor = Executors.newFixedThreadPool(1);
		executor.execute(() -> {
			try {
				mailService.sendExtensionEmail(enrol.getUser(), enrol);
			} catch (UnsupportedEncodingException | MessagingException | ParseException e) {
				e.printStackTrace();
			}
		});

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@Scheduled(cron = "0 30 4 * * *") // Executes at 04:30 (4:30 AM) every day
	public void markExpiredEnrollments() {
		String date = LocalDate.now().format(DateTimeFormatter.ISO_DATE);
		String endDate = LocalDate.now().minusDays(3).format(DateTimeFormatter.ISO_DATE);
		enrolDao.markExpiredEnrollments(date);

		List<Enrol> enrols = enrolDao.getExpiredCourseInTheLastThreeDays(date, endDate);

		try {
			mailService.sendTrainingExpiredEmail(enrols, date);
		} catch (UnsupportedEncodingException | MessagingException | ParseException e) {
			e.printStackTrace();
		}
	}

	public void extendEnrolmentExpirationDate(Enrol enrol, String numberOfDays) {
		enrol.setExpirationDate(numberOfDays);
		enrol.setStatus("Active");
		enrolDao.save(enrol);

		Executor executor = Executors.newFixedThreadPool(1);
		executor.execute(() -> {
			try {
				mailService.sendExtensionEmail(enrol.getUser(), enrol);
			} catch (UnsupportedEncodingException | MessagingException | ParseException e) {
				e.printStackTrace();
			}
		});

	}

	public ResponseEntity<String> extendCourseExpiryDate(Long courseId, int extendDays) {
		List<Enrol> enrols = enrolDao.findEnrolByCourseIdAndStatus(courseId, "Expired");
		String numberOfDays = getExpirationDate(extendDays);
		for (Enrol enrol : enrols) {
			extendEnrolmentExpirationDate(enrol, numberOfDays);
		}
		return new ResponseEntity<>(HttpStatus.OK);
	}

}
