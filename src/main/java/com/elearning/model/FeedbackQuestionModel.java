package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.FeedbackQuestion;

public class FeedbackQuestionModel {
	private long id;
	private String title;
	private String questionType;
	private int numberOfOptions;
	private String options;
	private String questionOrder;
	
	private long feedbackId;
	private String feedbackTitle;
	
	public FeedbackQuestionModel() {
		super();
		}
	public FeedbackQuestionModel(FeedbackQuestion feedbackQuestion) {
        BeanUtils.copyProperties(feedbackQuestion, this);
        if (feedbackQuestion.getFeedback() != null) {
           this.feedbackId = feedbackQuestion.getFeedback().getId();
           this.feedbackTitle = feedbackQuestion.getFeedback().getFeedbackTitle();
        }
      
    }
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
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
	public long getFeedbackId() {
		return feedbackId;
	}
	public void setFeedbackId(long feedbackId) {
		this.feedbackId = feedbackId;
	}
	public String getFeedbackTitle() {
		return feedbackTitle;
	}
	public void setFeedbackTitle(String feedbackTitle) {
		this.feedbackTitle = feedbackTitle;
	}

	
}
