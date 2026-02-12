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

import com.elearning.entity.Feedback;
import com.elearning.entity.FeedbackQuestion;
import com.elearning.entity.FeedbackResponse;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.FeedbackQuestionModel;
import com.elearning.service.FeedbackService;
import com.elearning.service.SessionAndUserLogService;

@RestController
@CrossOrigin()
public class FeedbackController {

	@Autowired
	private FeedbackService feedbackService;
	
	@Autowired
    private SessionAndUserLogService sessionService;
	
	@PostMapping("/addFeedback/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
	public Feedback addFeedback(@RequestBody Feedback response,@PathVariable(name="userId") String userName) {
	   	 String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

	    	User user = new User();
	    	user.setUserName(userName);
	    	
	    	UserLog userLog = new UserLog();
	    	userLog.setUser(user);
			userLog.setAction("Created a Feedback Named "+response.getFeedbackTitle());
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
		return feedbackService.addFeedback(response);
	}
	
	@GetMapping("/getFeedback")
    public List<Feedback> getFeedback() {
		return feedbackService.getFeedback();
	}
	
	@GetMapping("/getFeedbackByStatus/{status}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('USER')")
    public List<Feedback> getFeedbackByStatus(@PathVariable(name="status") int status) {
		return feedbackService.getFeedbackByStatus(status);
	}
	
	@DeleteMapping("/deleteFeedbackById/{id}")
	@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteFeedbackById(@PathVariable(name="id") Long id) {
		feedbackService.deleteFeedbackById(id);
		 return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@GetMapping("/getFeedbackById/{id}")
    public  Feedback getFeedbackById(@PathVariable("id") Long id) {
		return feedbackService.getFeedbackById(id);
	}
	
	@PutMapping("/updateFeedbackById/{id}/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
    public Feedback updateFeedbackById(@PathVariable(name="id") Long id,@PathVariable(name="userId") String userName,@RequestBody Feedback response) {

		Feedback existing = feedbackService.getFeedbackById(id);
		if(existing!=null) {
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

	    	User user = new User();
	    	user.setUserName(userName);
	    	
	    	UserLog userLog = new UserLog();
	    	userLog.setUser(user);
			userLog.setAction("Made some changes on a Feedback named "+existing.getFeedbackTitle());
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			
			existing.setFeedbackDescription(response.getFeedbackDescription());
			existing.setFeedbackTitle(response.getFeedbackTitle());
			return feedbackService.addFeedback(existing);
		}
		return null;
	}
	
	

	@PostMapping("/addFeedbackQuestion/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
	public FeedbackQuestion addFeedbackQuestion(@RequestBody FeedbackQuestionModel question,@PathVariable(name="userId") String userName) {
   	 String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		User user = new User();
		user.setUserName(userName);

		FeedbackQuestion questionAdd = new FeedbackQuestion(question);
		FeedbackQuestion addedSurvery = feedbackService.addFeedbackQuestion(questionAdd);
		UserLog userLog = new UserLog();
		userLog.setUser(user);
		userLog.setAction("Added Feedback Question from a survey named "+addedSurvery.getFeedback().getFeedbackTitle());
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return addedSurvery;
	}
	
	@GetMapping("/getFeedbackQuestions")
    public List<FeedbackQuestionModel> getFeedbackQuestions() {
		return feedbackService.getFeedbackQuestion();
	}
	
	@GetMapping("/getFeedbackQuestionByFeedbackId/{id}")
    public List<FeedbackQuestionModel> getFeedbackQuestionByFeedbackId(@PathVariable("id") Long id) {
		return feedbackService.getFeedbackQuestionByFeedbackId(id);
	}
	
	@GetMapping("/getFeedbackQuestionById/{id}")
    public FeedbackQuestionModel getFeedbackQuestionById(@PathVariable("id") Long id) {
		return feedbackService.getFeedbackQuestionByIdFront(id);
	}
	
	@DeleteMapping("/deleteFeedbackQuestion/{id}/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteFeedbackQuestion(@PathVariable("id") Long id,@PathVariable(name="userId") String userName) {
		FeedbackQuestion existing = feedbackService.getFeedbackQuestionById(id);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		User user = new User();
		user.setUserName(userName);
		
		UserLog userLog = new UserLog();
		userLog.setUser(user);
		userLog.setAction("Deleted Feedback Questionon from a survery named "+existing.getFeedback().getFeedbackTitle());
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		feedbackService.deleteFeedbackQuestionById(id);
		return new  ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/updateFeedbackQuestionById/{id}/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
    public FeedbackQuestion updateFeedbackQuestionById(@PathVariable(name="id") Long id,@PathVariable(name="userId") String userName,@RequestBody FeedbackQuestionModel question) {
		FeedbackQuestion existing = feedbackService.getFeedbackQuestionById(id);
		if(existing!=null) {
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

			User user = new User();
			user.setUserName(userName);
			
			UserLog userLog = new UserLog();
			userLog.setUser(user);
			userLog.setAction("Updated Feedback Question from a survey named "+existing.getFeedback().getFeedbackTitle());
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			existing.setNumberOfOptions(question.getNumberOfOptions());
			existing.setQuestionType(question.getQuestionType());
			existing.setTitle(question.getTitle());
			existing.setQuestionOrder(question.getQuestionOrder());
			existing.setOptions(question.getOptions());
			
			return feedbackService.addFeedbackQuestion(existing);
		}
		return null;
	}
	

		//	feedback analysis
		    @PostMapping("/addCourseFeedbackAnswers")
		    @PreAuthorize("hasRole('USER')")
		    public ResponseEntity<String> addCourseFeedbackAnswers(@RequestBody List<FeedbackResponse> feedbackResponses) {
		        feedbackService.addCourseFeedbackAnswers(feedbackResponses);
				    return new ResponseEntity<>(HttpStatus.OK);
			    }
		    
			@GetMapping("/getCourseFeedbackByUidandCid/{userId}/{courseId}")
		    public 	List<FeedbackResponse>  getCourseFeedbackByUidandCid(@PathVariable(name="userId") String userId,@PathVariable(name="courseId") Long courseId) {
				return feedbackService.getCourseFeedbackByUidandCid(userId,courseId);
			}
			
			@GetMapping("/getFeedbackAnalysisDataByCourseId/{id}")
			@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
		    public List<FeedbackResponse> getFeedbackAnalysisDataByCourseId(@PathVariable("id") Long id) {
				return feedbackService.getFeedbackAnalysisDataByCourseId(id);
			}

	
}
