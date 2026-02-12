package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.SurveyQuestion;

public class SurveyQuestionModel {

	private long id;
	private long surveyId;
	private String surveyTitle;
	private String title;
	
	private String questionType;
	private int numberOfOptions;
	
	private String options;
	
	private String questionOrder;
	
	public SurveyQuestionModel() {
		super();
		}
	public SurveyQuestionModel(SurveyQuestion surveyQuestion) {
        BeanUtils.copyProperties(surveyQuestion, this);
        if (surveyQuestion.getSurvey() != null) {
           this.surveyId = surveyQuestion.getSurvey().getId();
           this.surveyTitle = surveyQuestion.getSurvey().getSurveyTitle();
        }
      
    }
	
	public String getSurveyTitle() {
		return surveyTitle;
	}
	public void setSurveyTitle(String surveyTitle) {
		this.surveyTitle = surveyTitle;
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	public long getSurveyId() {
		return surveyId;
	}
	public void setSurveyId(long surveyId) {
		this.surveyId = surveyId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getQuestionType() {
		return questionType;
	}
	public void setQuestionType(String questionType) {
		this.questionType = questionType;
	}
	public int getNumberOfOptions() {
		return numberOfOptions;
	}
	public void setNumberOfOptions(int numberOfOptions) {
		this.numberOfOptions = numberOfOptions;
	}
	public String getOptions() {
		return options;
	}
	public void setOptions(String options) {
		this.options = options;
	}
	public String getQuestionOrder() {
		return questionOrder;
	}
	public void setQuestionOrder(String questionOrder) {
		this.questionOrder = questionOrder;
	}

}
