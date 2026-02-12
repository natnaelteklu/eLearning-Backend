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

import com.elearning.entity.Question;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.QuestionModel;
import com.elearning.service.QuestionService;
import com.elearning.service.SessionAndUserLogService;

@RestController
@CrossOrigin()
public class QuestionController {

	@Autowired
	private QuestionService questionService;
	@Autowired
    private SessionAndUserLogService sessionService;

    
	@PostMapping("/addQuestion/{userName}")
	@PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
    public  Question addQuestion(@RequestBody QuestionModel question,@PathVariable("userName") String userName) {	
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		
		UserLog userLog = new UserLog();
		userLog.setAction("Added Question:"+question.getTitle());
	    	User user = new User();
	    	user.setUserName(userName);
	    	userLog.setUser(user);
	     userLog.setDateTime(timeStamp);
	     sessionService.addUserLog(userLog);
	     Question questionAdd = new Question(question);
		return questionService.addQuestion(questionAdd);
		}
	
    @GetMapping("/getQuestionsByQuizId/{id}")
    public List<QuestionModel> getQuestionsByQuizId(@PathVariable("id") Long id) {
		return questionService.getQuestionsByQuizId(id);
    }
    @GetMapping("/getQuestionById/{id}")
    public QuestionModel getQuestionsById(@PathVariable("id") Long id) {
		return questionService.getQuestionsById(id);
    }
    
    @PutMapping("/updateQuestionByid/{id}")
    @PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
    public ResponseEntity<String> updateQuestionById(@RequestBody QuestionModel question,@PathVariable(name="id") Long id){
    	return questionService.updateQuestionById(id,question);
    }
    
    @DeleteMapping("/deleteQuestionById/{id}/{userName}")
    @PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
    public ResponseEntity<String> deleteQuestionById(@PathVariable("id") Long id,@PathVariable("userName") String userName) {
		  questionService.deleteQuestionById(id);
		  String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		  UserLog userLog = new UserLog();
		  
		  userLog.setAction("Deleted one Question");
		    	User user = new User();
		    	user.setUserName(userName);
		    	userLog.setUser(user);
		     userLog.setDateTime(timeStamp);
		     sessionService.addUserLog(userLog);
    	 return new ResponseEntity<>(HttpStatus.OK);
    }
}
