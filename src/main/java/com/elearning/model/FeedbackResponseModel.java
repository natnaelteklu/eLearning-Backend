package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.FeedbackResponse;

public class FeedbackResponseModel {
	
	private int id;
	private String userId;
	private String questionId;
	private String feedbackId;
	private String response;
	private long courseId;
	private String courseTitle;
	
	public FeedbackResponseModel() {
		super();
		}
	
//	public FeedbackResponseModel(FeedbackResponse feedBack) {
//        BeanUtils.copyProperties(feedBack, this);
//        if (feedBack.getCourse() != null) {
//           this.courseId =feedBack.getCourse().getId();
//           this.courseTitle =feedBack.getCourse().getTitle();
//        }
//  
//    }
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getQuestionId() {
		return questionId;
	}
	public void setQuestionId(String questionId) {
		this.questionId = questionId;
	}
	public String getFeedbackId() {
		return feedbackId;
	}
	public void setFeedbackId(String feedbackId) {
		this.feedbackId = feedbackId;
	}
	public long getCourseId() {
		return courseId;
	}
	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}

	public String getCourseTitle() {
		return courseTitle;
	}

	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}
	
	

}
