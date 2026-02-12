package com.elearning.controller;

import java.text.SimpleDateFormat;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.elearning.entity.ExamResult;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.ExamResultModel;
import com.elearning.service.ExamResultService;
import com.elearning.service.SessionAndUserLogService;

@RestController
@CrossOrigin()
public class ExamResultController {

	@Autowired
	private ExamResultService resultService;
	@Autowired
	private SessionAndUserLogService sessionService;

	private static final Logger logger = LoggerFactory.getLogger(ExamResultController.class);

	@PostMapping("/addExamResult")
	@PreAuthorize("hasRole('USER')")
	public ExamResult addExamResult(@RequestBody ExamResultModel result) throws Exception {
		ExamResult checkResult = resultService.getResultByExamIdandUserId(result.getExamId(), result.getUserId());
        
		if (checkResult != null) {
			int allowedAttempt = checkResult.getAllowedAttempts();
			if (allowedAttempt <= 0) {
				allowedAttempt = 1;
			}
			int trial = allowedAttempt - checkResult.getNoOfAttempts();
			// trial = trial + 1;
			if (trial == 0) {
				throw new Exception("Total attempts excceds the allowed trail attempt");
			}
			checkResult.setAllowedAttempts(allowedAttempt);
			checkResult.setNoOfAttempts(checkResult.getNoOfAttempts() + 1);
			if (Integer.valueOf(checkResult.getResult()) < Integer.valueOf(result.getResult()))
				checkResult.setResult(result.getResult());
			checkResult.setTotalQuestions(result.getTotalQuestions());
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
			UserLog userLog = new UserLog();
			userLog.setAction("Taken One Exam Number of trials = " + (checkResult.getNoOfAttempts() + 1));

			User user = new User();
			user.setUserName(result.getUserId());
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			return resultService.addExamResult(checkResult);
		} else {
		
			result.setNoOfAttempts(1);
			result.setAllowedAttempts(1);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
			UserLog userLog = new UserLog();
			userLog.setAction("Taken One Exam Number of trials = " + result.getNoOfAttempts());
			User user = new User();
			user.setUserName(result.getUserId());
			userLog.setUser(user);
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			ExamResult examResult = new ExamResult(result);
			return resultService.addExamResult(examResult);
		}
	}

	@GetMapping({ "/getNoOfAttemptByUserIdAndQuizId/{userId}/{quizId}" })
	public ExamResultModel getNoOfAttemptByUserIdAndQuizId(@PathVariable(name = "userId") String userName,
			@PathVariable(name = "quizId") Long id) {
		return resultService.getResultByExamIdandUserIds(id, userName);
	}

	@GetMapping({ "/studentResult" })
	public List<ExamResultModel> getStudentResult() {
		return resultService.getStudentResult();
	}
}
