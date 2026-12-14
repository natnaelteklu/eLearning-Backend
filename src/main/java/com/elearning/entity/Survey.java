package com.elearning.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;


/**
 * The persistent class for the SURVEY database table.
 * 
 */
@Entity
@NamedQuery(name="Survey.findAll", query="SELECT s FROM Survey s")
public class Survey implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Lob
	@Column(name="SERVEY_DESCRIPTION")
	private String serveyDescription;

	private int status;

	@Column(name="SURVEY_TITLE")
	private String surveyTitle;

	//bi-directional many-to-one association to Surveyquestion
	@JsonIgnore
	@OneToMany(mappedBy="survey",cascade = {CascadeType.REMOVE})
	private List<SurveyQuestion> surveyquestions;

	public Survey() {
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getServeyDescription() {
		return this.serveyDescription;
	}

	public void setServeyDescription(String serveyDescription) {
		this.serveyDescription = serveyDescription;
	}

	public int getStatus() {
		return this.status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getSurveyTitle() {
		return this.surveyTitle;
	}

	public void setSurveyTitle(String surveyTitle) {
		this.surveyTitle = surveyTitle;
	}

	public List<SurveyQuestion> getSurveyquestions() {
		return this.surveyquestions;
	}

	public void setSurveyquestions(List<SurveyQuestion> surveyquestions) {
		this.surveyquestions = surveyquestions;
	}

	public SurveyQuestion addSurveyquestion(SurveyQuestion surveyquestion) {
		getSurveyquestions().add(surveyquestion);
		surveyquestion.setSurvey(this);

		return surveyquestion;
	}

	public SurveyQuestion removeSurveyquestion(SurveyQuestion surveyquestion) {
		getSurveyquestions().remove(surveyquestion);
		surveyquestion.setSurvey(null);

		return surveyquestion;
	}

}