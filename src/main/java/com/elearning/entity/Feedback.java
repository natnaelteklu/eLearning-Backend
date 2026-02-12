package com.elearning.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@NamedQuery(name="Feedback.findAll", query="SELECT s FROM Feedback s")
public class Feedback {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Lob
	@Column(name="FEEDBACK_DESCRIPTION")
	private String feedbackDescription;

	private int status;

	@Column(name="FEEDBACK_TITLE")
	private String feedbackTitle;
	
	//bi-directional many-to-one association to Surveyquestion
	@JsonIgnore
	@OneToMany(mappedBy="feedback",cascade = {CascadeType.REMOVE})
	private List<FeedbackQuestion> feedbackquestions;

	public Feedback() {
		
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getFeedbackDescription() {
		return feedbackDescription;
	}

	public void setFeedbackDescription(String feedbackDescription) {
		this.feedbackDescription = feedbackDescription;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getFeedbackTitle() {
		return feedbackTitle;
	}

	public void setFeedbackTitle(String feedbackTitle) {
		this.feedbackTitle = feedbackTitle;
	}

	public List<FeedbackQuestion> getFeedbackquestions() {
		return feedbackquestions;
	}

	public void setFeedbackquestions(List<FeedbackQuestion> feedbackquestions) {
		this.feedbackquestions = feedbackquestions;
	}

	
	
}
