package com.elearning.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name="FEEDBACKRESPONSE")
@NamedQuery(name="FeedbackResponse.findAll", query="SELECT s FROM FeedbackResponse s")
public class FeedbackResponse {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="QUESTION_ID")
	private long questionId;

	private String response;

	@Column(name="FEEDBACK_ID")
	private long feedbackId;

	@Column(name="USER_ID")
	private String userId;
	
	private long courseId;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getQuestionId() {
		return questionId;
	}

	public void setQuestionId(long questionId) {
		this.questionId = questionId;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	public long getFeedbackId() {
		return feedbackId;
	}

	public void setFeedbackId(long feedbackId) {
		this.feedbackId = feedbackId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public long getCourseId() {
		return courseId;
	}

	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}
	
//	@ManyToOne
//	@JoinColumn(name="COURSE_ID")
//	private Course course;
//
//	
//	
//	public FeedbackResponse() {
//		super();
//	}
//
//	public FeedbackResponse(FeedbackResponseModel responeModel) {
//		BeanUtils.copyProperties(responeModel, this);
//		Course course = new Course();
//		course.setId(responeModel.getCourseId());
//		this.setCourse(course);
//	}
	
		

	
	
}
