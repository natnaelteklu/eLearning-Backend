package com.elearning.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.elearning.dao.CourseDao;
import com.elearning.dao.FeedbackDao;
import com.elearning.dao.FeedbackQuestionDao;
import com.elearning.dao.FeedbackResponsesDao;
import com.elearning.entity.Feedback;
import com.elearning.entity.FeedbackQuestion;
import com.elearning.entity.FeedbackResponse;
import com.elearning.model.FeedbackQuestionModel;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class FeedbackService {

	@Autowired
	private FeedbackQuestionDao feedbackQuestionDao;
	
	@Autowired
	private FeedbackResponsesDao feedbackResponsesDao;

	@Autowired
	private FeedbackDao feedbackDao;
	

	@Autowired
	private CourseDao courseDao;
	 private final ObjectMapper objectMapper = new ObjectMapper();
	

	public Feedback addFeedback(Feedback response) {
	
		return feedbackDao.save(response);
	}

	public List<Feedback> getFeedback() {
		return feedbackDao.findAll();
	}

	public Feedback getFeedbackById(Long id) {
	
		return feedbackDao.findById(id).orElse(null);
	}

	public void deleteFeedbackById(Long id) {
		feedbackDao.deleteById(id);
	}

	public FeedbackQuestion addFeedbackQuestion(FeedbackQuestion question) {
		System.out.println("I am here");
		return feedbackQuestionDao.save(question);
	}

	public List<FeedbackQuestionModel> getFeedbackQuestion() {
		
	    return feedbackQuestionDao.findAll().stream()
	                .map(FeedbackQuestionModel::new)
	                .sorted(Comparator.comparing(FeedbackQuestionModel::getId))
	                .collect(Collectors.toList());
		
	}

	public List<FeedbackQuestionModel> getFeedbackQuestionByFeedbackId(Long id) {
			
		    return feedbackQuestionDao.findByfeedbackId(id).stream()
	                .map(FeedbackQuestionModel::new)
	                .sorted(Comparator.comparing(FeedbackQuestionModel::getId))
	                .collect(Collectors.toList());
		
	}
	

	public void deleteFeedbackQuestionById(Long id) {
		 feedbackQuestionDao.deleteById(id);
	}

	public FeedbackQuestion getFeedbackQuestionById(Long id) {
		return feedbackQuestionDao.findById(id).orElse(null);
	}
	
	public FeedbackQuestionModel getFeedbackQuestionByIdFront(Long id) {
		   FeedbackQuestion feedbacks = feedbackQuestionDao.findById(id).orElse(null);
		   if(feedbacks != null) {
			FeedbackQuestionModel models = new FeedbackQuestionModel(feedbacks);
			return models;
		   }
		   return null;
		
	}



	public List<Feedback> getFeedbackByStatus(int status) {
		return feedbackDao.findBystatus(status);
	}


//
//	public int getTotalResponsesByQId(Long id) {
//		return feedbackResponsesDao.getTotalResponsesByQId(id);
//	}



	public List<FeedbackResponse>  getCourseFeedbackByUidandCid(String userId, Long courseId) {
		return feedbackResponsesDao.getByUserIdAndCourseId(userId,courseId);

	}

	public List<FeedbackResponse> getFeedbackAnalysisDataByCourseId(Long id) {
			return feedbackResponsesDao.findBycourseId(id);
	
	}

	public ResponseEntity<String> addCourseFeedbackAnswers(List<FeedbackResponse> feedbackResponses) {
     
        feedbackResponsesDao.saveAll(feedbackResponses);

        return new ResponseEntity<>(HttpStatus.OK);
    }


}
