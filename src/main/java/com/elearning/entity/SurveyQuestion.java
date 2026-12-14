package com.elearning.entity;

import java.io.Serializable;
import java.math.BigDecimal;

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

import com.elearning.model.SurveyQuestionModel;


/**
 * The persistent class for the SURVEYQUESTION database table.
 * 
 */
@Entity
@Table(name="SURVEYQUESTION")
@NamedQuery(name="SurveyQuestion.findAll", query="SELECT s FROM SurveyQuestion s")
public class SurveyQuestion implements Serializable {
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
	private Survey survey;

	public SurveyQuestion() {
		super();
	}
	public SurveyQuestion(SurveyQuestionModel surveyModel) {
		BeanUtils.copyProperties(surveyModel, this);
		Survey survey = new Survey();
		survey.setId(surveyModel.getSurveyId());
		this.setSurvey(survey);
	}
	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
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

	public String getQuestionOrder() {
		return this.questionOrder;
	}

	public void setQuestionOrder(String questionOrder) {
		this.questionOrder = questionOrder;
	}

	public String getQuestionType() {
		return this.questionType;
	}

	public void setQuestionType(String questionType) {
		this.questionType = questionType;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Survey getSurvey() {
		return this.survey;
	}

	public void setSurvey(Survey survey) {
		this.survey = survey;
	}

}