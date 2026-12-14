package com.elearning.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

import org.hibernate.annotations.ColumnDefault;
import org.springframework.beans.BeanUtils;

import com.elearning.model.ExamResultModel;

/**
 * The persistent class for the EXAM_RESULT database table.
 * 
 */
@Entity
@Table(name = "EXAM_RESULT")
@NamedQuery(name = "ExamResult.findAll", query = "SELECT e FROM ExamResult e")
public class ExamResult implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "NO_OF_ATTEMPTS")
	private int noOfAttempts;
	
	private int allowedAttempts;

	@Column(name = "RESULT")
	private String result;

	@Column(name = "TOTAL_QUESTIONS")
	private int totalQuestions;

	// bi-directional many-to-one association to Course
	@ManyToOne
	private Course course;

	// bi-directional many-to-one association to Lesson
	@ManyToOne
	@JoinColumn(name = "EXAM_ID")
	private Lesson lesson;

	// bi-directional many-to-one association to User
	@ManyToOne
	@JoinColumn(name = "USER_ID")
	private User user;

	public ExamResult() {
		super();
	}

	public ExamResult(ExamResultModel examModel) {
		BeanUtils.copyProperties(examModel, this);
		Course course = new Course();
		course.setId(examModel.getCourseId());
		this.setCourse(course);
		User user = new User();
		user.setUserName(examModel.getUserId());
		this.setUser(user);
		Lesson lesson = new Lesson();
		lesson.setId(examModel.getExamId());
		this.setLesson(lesson);
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getNoOfAttempts() {
		return this.noOfAttempts;
	}

	public void setNoOfAttempts(int noOfAttempts) {
		this.noOfAttempts = noOfAttempts;
	}

	public String getResult() {
		return this.result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public int getTotalQuestions() {
		return this.totalQuestions;
	}

	public void setTotalQuestions(int totalQuestions) {
		this.totalQuestions = totalQuestions;
	}

	public Course getCourse() {
		return this.course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Lesson getLesson() {
		return this.lesson;
	}

	public void setLesson(Lesson lesson) {
		this.lesson = lesson;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public int getAllowedAttempts() {
		return allowedAttempts;
	}

	public void setAllowedAttempts(int allowedAttempts) {
		this.allowedAttempts = allowedAttempts;
	}

}