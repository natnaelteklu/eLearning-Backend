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

import com.elearning.dao.SurveyResponsesDao.Responses;
import com.elearning.entity.Survey;
import com.elearning.entity.SurveyQuestion;
import com.elearning.entity.SurveyResponse;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.SurveyQuestionModel;
import com.elearning.service.SessionAndUserLogService;
import com.elearning.service.SurveyService;

@RestController
@CrossOrigin()
public class SurveyController {

	@Autowired
	private SurveyService surveyService;
	
	 @Autowired
	    private SessionAndUserLogService sessionService;
	 

	
	
	@PostMapping("/addsurveyResponse")
	public ResponseEntity<String> addTrainingNeedResponse(@RequestBody List<SurveyResponse> responses) {
		
		surveyService.addResponses(responses);
		 return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@GetMapping("/getSurveyResponseByUserId/{surveyId}/{userId}")
    public List<SurveyResponse> getSurveyResponseByUserId(@PathVariable(name="surveyId") String surveyId,@PathVariable(name="userId") String userName) {
		return surveyService.getSurveyResponseByUserId(surveyId,userName);
	}
	
	@PostMapping("/addSurvey/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
	public Survey addSurvey(@RequestBody Survey response,@PathVariable(name="userId") String userName) {
	   	 String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

	    	User user = new User();
	    	user.setUserName(userName);
	    	
	    	UserLog userLog = new UserLog();
	    	userLog.setUser(user);
			userLog.setAction("Created a Survey Named "+response.getSurveyTitle());
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
		return surveyService.addSurvey(response);
	}
	
	@GetMapping("/getSurvey")
    public List<Survey> getSurvey() {
		return surveyService.getSurvey();
	}
	
	@GetMapping("/getSurveyByStatus/{status}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('USER')")
    public List<Survey> getSurveyByStatus(@PathVariable(name="status") int status) {
		return surveyService.getSurveyByStatus(status);
	}
	
	@DeleteMapping("/deleteSurveyById/{id}")
	@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteSurveyById(@PathVariable(name="id") Long id) {
		 surveyService.deleteSurveyById(id);
		 return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@GetMapping("/getSurveyById/{id}")
    public  Survey getSurveyById(@PathVariable("id") Long id) {
		return surveyService.getSurveyById(id);
	}
	@GetMapping("/getSurveyResponsesByQId/{id}")
    public  List<Responses> getSurveyResponsesByQId(@PathVariable("id") Long id) {
		return surveyService.getSurveyResponsesByQId(id);
	}
	
	@GetMapping("/getTotalResponsesByQId/{id}")
    public  int getTotalResponsesByQId(@PathVariable("id") Long id) {
		return surveyService.getTotalResponsesByQId(id);
	}
	
	@PutMapping("/updateSurveyById/{id}/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
    public Survey updateSurveyById(@PathVariable(name="id") Long id,@PathVariable(name="userId") String userName,@RequestBody Survey response) {
		
		Survey existing = surveyService.getSurveyById(id);
		if(existing!=null) {
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

	    	User user = new User();
	    	user.setUserName(userName);
	    	
	    	UserLog userLog = new UserLog();
	    	userLog.setUser(user);
			userLog.setAction("Made some changes on a Survey named "+existing.getSurveyTitle());
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			existing.setServeyDescription(response.getServeyDescription());
			existing.setSurveyTitle(response.getSurveyTitle());
			return surveyService.addSurvey(existing);
		}
		return null;
	}
	

	
	 @PutMapping("/updateSurveyStatus/{id}/{userId}")
	 @PreAuthorize("hasRole('ADMIN')")
	    public void updateStatus(@PathVariable("id") Long id, @RequestBody int status,@PathVariable("userId") String userName) {
		 Survey existing = surveyService.getSurveyById(id);
		    existing.setStatus(status);
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
			UserLog userLog = new UserLog();

			if(status==1)
			userLog.setAction("Made Survey "+existing.getSurveyTitle()+" Active");
			if(status==0)
			userLog.setAction("Made Survey "+existing.getSurveyTitle()+" Deactive");
	    	User user = new User();
	    	user.setUserName(userName);
	    	userLog.setUser(user);
		    userLog.setDateTime(timeStamp);
		    sessionService.addUserLog(userLog);
		    surveyService.addSurvey(existing);	
	    }
	
	//Survey Question Controller
	@PostMapping("/addSurveyQuestion/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
	public SurveyQuestion addSurveyQuestion(@RequestBody SurveyQuestionModel question,@PathVariable(name="userId") String userName) {
   	 String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		User user = new User();
		user.setUserName(userName);

		SurveyQuestion questionAdd = new SurveyQuestion(question);
		SurveyQuestion addedSurvery = surveyService.addSurveyQuestion(questionAdd);
		UserLog userLog = new UserLog();
		userLog.setUser(user);
		userLog.setAction("Added Survey Question from a survey named "+addedSurvery.getSurvey().getSurveyTitle());
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		return addedSurvery;
	}
	
	@GetMapping("/getSurveyQuestion")
    public List<SurveyQuestionModel> getSurveyQuestion() {
		return surveyService.getSurveyQuestion();
	}
	
	@GetMapping("/getSurveyQuestionBysurveyId/{id}")
    public List<SurveyQuestionModel> getSurveyQuestionBysurveyId(@PathVariable("id") Long id) {
		return surveyService.getSurveyQuestionBysurveyId(id);
	}
	
	@GetMapping("/getSurveyQuestionById/{id}")
    public SurveyQuestionModel getSurveyQuestionById(@PathVariable("id") Long id) {
		return surveyService.getSurveyQuestionByIdFront(id);
	}
	
	@DeleteMapping("/deleteSurveyQuestion/{id}/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteSurveyQuestionById(@PathVariable("id") Long id,@PathVariable(name="userId") String userName) {
		SurveyQuestion existing = surveyService.getSurveyQuestionById(id);
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		User user = new User();
		user.setUserName(userName);
		
		UserLog userLog = new UserLog();
		userLog.setUser(user);
		userLog.setAction("Deleted Survey Questionon from a survery named "+existing.getSurvey().getSurveyTitle());
		userLog.setDateTime(timeStamp);
		sessionService.addUserLog(userLog);
		surveyService.deleteSurveyQuestionById(id);
		return new  ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/updateSurveyQuestionById/{id}/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
    public SurveyQuestion updateSurveyQuestionById(@PathVariable(name="id") Long id,@PathVariable(name="userId") String userName,@RequestBody SurveyQuestionModel question) {
		SurveyQuestion existing = surveyService.getSurveyQuestionById(id);
		if(existing!=null) {
			String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

			User user = new User();
			user.setUserName(userName);
			
			UserLog userLog = new UserLog();
			userLog.setUser(user);
			userLog.setAction("Updated Survey Question from a survey named "+existing.getSurvey().getSurveyTitle());
			userLog.setDateTime(timeStamp);
			sessionService.addUserLog(userLog);
			existing.setNumberOfOptions(question.getNumberOfOptions());
			existing.setQuestionType(question.getQuestionType());
			existing.setTitle(question.getTitle());
			existing.setQuestionOrder(question.getQuestionOrder());
			existing.setOptions(question.getOptions());
			
			return surveyService.addSurveyQuestion(existing);
		}
		return null;
	}
	
}
