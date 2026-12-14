package com.elearning.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

import org.springframework.beans.BeanUtils;

import com.elearning.model.FeedbackQuestionModel;

@Entity
@Table(name="FEEDBACKQUESTION")
@NamedQuery(name="FeedbackQuestion.findAll", query="SELECT s FROM FeedbackQuestion s")
public class FeedbackQuestion {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="NUMBER_OF_OPTIONS")
	private int numberOfOptions;

	@Lob
	private String options;

	@Column(name="QUESTION_ORDER")
	private String questionOrder;

	@Column(name="QUESTION_TYPE")
	private String questionType;

	@Lob
	private String title;

	//bi-directional many-to-one association to Survey
	@ManyToOne
	private Feedback feedback;

	public FeedbackQuestion() {
		super();
	}
	public FeedbackQuestion(FeedbackQuestionModel feedbackModel) {
		BeanUtils.copyProperties(feedbackModel, this);
		Feedback feedback = new Feedback();
		feedback.setId(feedbackModel.getFeedbackId());
		this.setFeedback(feedback);
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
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
	public String getQuestionType() {
		return questionType;
	}
	public void setQuestionType(String questionType) {
		this.questionType = questionType;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Feedback getFeedback() {
		return feedback;
	}
	public void setFeedback(Feedback feedback) {
		this.feedback = feedback;
	}
	
	
}
