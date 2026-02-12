package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.Question;

public class QuestionModel {

	private long id;
	private long quizId;
	
	private String title;
	
	private String type;
	private int numberOfOptions;
	
	private String options;
	
	private String correctAnswers;
	private int questionOrder;
	
	public QuestionModel() {
		super();
		}
	
	public QuestionModel(Question question) {
        BeanUtils.copyProperties(question, this);
        if (question.getLesson() != null) {
           this.quizId =question.getLesson().getId();
        }
    }
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public long getQuizId() {
		return quizId;
	}
	public void setQuizId(long quizId) {
		this.quizId = quizId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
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
	public String getCorrectAnswers() {
		return correctAnswers;
	}
	public void setCorrectAnswers(String correctAnswers) {
		this.correctAnswers = correctAnswers;
	}
	public int getQuestionOrder() {
		return questionOrder;
	}
	public void setQuestionOrder(int questionOrder) {
		this.questionOrder = questionOrder;
	}
	
	
	
}
