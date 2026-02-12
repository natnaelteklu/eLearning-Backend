package com.elearning.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.SurveyDao;
import com.elearning.dao.SurveyQuestionDao;
import com.elearning.dao.SurveyResponsesDao;
import com.elearning.dao.SurveyResponsesDao.Responses;
import com.elearning.entity.Survey;
import com.elearning.entity.SurveyQuestion;
import com.elearning.entity.SurveyResponse;
import com.elearning.model.SurveyQuestionModel;

@Service
public class SurveyService {

	@Autowired
	private SurveyQuestionDao surveyQuestionDao;
	
	@Autowired
	private SurveyResponsesDao surveyResponsesDao;

	@Autowired
	private SurveyDao surveyDaos;
	
	public SurveyResponse addResponses(List<SurveyResponse> responses) {
		 surveyResponsesDao.saveAll(responses);
		 return null;
	}
	
	public SurveyResponse addResponse(SurveyResponse responses) {
		 surveyResponsesDao.save(responses);
		 return null;
	}




	public Survey addSurvey(Survey response) {
	
		return surveyDaos.save(response);
	}

	public List<Survey> getSurvey() {
		return surveyDaos.findAll();
	}

	public Survey getSurveyById(Long id) {
	
		return surveyDaos.findByid(id);
	}

	public void deleteSurveyById(Long id) {
		 surveyDaos.deleteById(id);
	}

	public SurveyQuestion addSurveyQuestion(SurveyQuestion question) {
		return surveyQuestionDao.save(question);
	}

	public List<SurveyQuestionModel> getSurveyQuestion() {
		   List<SurveyQuestion> feedbacks = surveyQuestionDao.findAll();
			List<SurveyQuestionModel> models = new ArrayList<>();
			for(SurveyQuestion feedback:feedbacks) {
				SurveyQuestionModel model = new SurveyQuestionModel(feedback);
				models.add(model);
			}
			return models;
		
	}

	public List<SurveyQuestionModel> getSurveyQuestionBysurveyId(Long id) {
	    return surveyQuestionDao.findBysurveyId(id).stream()
                .map(SurveyQuestionModel::new)
                .sorted(Comparator.comparing(SurveyQuestionModel::getId).reversed())
                .collect(Collectors.toList());
		
	}

	public void deleteSurveyQuestionById(Long id) {
		 surveyQuestionDao.deleteById(id);
	}

	public SurveyQuestion getSurveyQuestionById(Long id) {
		return surveyQuestionDao.findByid(id);
	}
	public SurveyQuestionModel getSurveyQuestionByIdFront(Long id) {
		   SurveyQuestion feedbacks = surveyQuestionDao.findByid(id);
		   if(feedbacks != null) {
			SurveyQuestionModel models = new SurveyQuestionModel(feedbacks);
			return models;
		   }
		   return null;
		
	}

	public List<SurveyResponse> getSurveyResponseByUserId(String surveyId, String userName) {
		return surveyResponsesDao.getResponseByUserIdandSurveyId(surveyId,userName);
	}

	public List<Survey> getSurveyByStatus(int status) {
		return surveyDaos.findBystatus(status);
	}

	public List<Responses> getSurveyResponsesByQId(Long id) {
		return surveyResponsesDao.getSurveyResponsesByQId(id);
	}

	public int getTotalResponsesByQId(Long id) {
		
		return surveyResponsesDao.getTotalResponsesByQId(id);
	}


	
	
}
