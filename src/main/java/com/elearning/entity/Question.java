package com.elearning.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;

import org.springframework.beans.BeanUtils;

import com.elearning.model.QuestionModel;
/**
 * The persistent class for the QUESTION database table.
 * 
 */
@Entity
@NamedQuery(name="Question.findAll", query="SELECT q FROM Question q")
public class Question implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="CORRECT_ANSWERS")
	private String correctAnswers;

	@Column(name="NUMBER_OF_OPTIONS")
	private int numberOfOptions;

	@Lob
	private String options;

	@Column(name="QUESTION_ORDER")
	private BigDecimal questionOrder;

	@Lob
	private String title;

	@Column(name="TYPE")
	private String type;

	//bi-directional many-to-one association to Lesson
	@ManyToOne
	@JoinColumn(name="QUIZ_ID")
	private Lesson lesson;

	public Question() {
		super();
	}
	public Question(QuestionModel examModel) {
		BeanUtils.copyProperties(examModel, this);
		Lesson lesson = new Lesson();
		lesson.setId(examModel.getQuizId());
		this.setLesson(lesson);
	}
	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCorrectAnswers() {
		return this.correctAnswers;
	}

	public void setCorrectAnswers(String correctAnswers) {
		this.correctAnswers = correctAnswers;
	}

	public int getNumberOfOptions() {
		return this.numberOfOptions;
	}

	public void setNumberOfOptions(int numberOfOptions) {
		this.numberOfOptions = numberOfOptions;
	}

	public String getOptions() {
		return this.options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	public BigDecimal getQuestionOrder() {
		return this.questionOrder;
	}

	public void setQuestionOrder(BigDecimal questionOrder) {
		this.questionOrder = questionOrder;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Lesson getLesson() {
		return this.lesson;
	}

	public void setLesson(Lesson lesson) {
		this.lesson = lesson;
	}

}