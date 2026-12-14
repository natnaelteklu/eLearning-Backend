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

import org.springframework.beans.BeanUtils;

import com.elearning.model.EnrolModel;

/**
 * The persistent class for the ENROL database table.
 * 
 */
@Entity
@NamedQuery(name = "Enrol.findAll", query = "SELECT e FROM Enrol e")
public class Enrol implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "COMPLETE_DATE")
	private String completeDate;

	@Column(name = "COMPLETED_LESSONS")
	private String completedLessons;

	@Column(name = "DATE_ADDED")
	private String dateAdded;

	@Column(name = "LAST_MODIFIED")
	private String lastModified;

	private Double progress;
	
	private String  score;
	private String results;

	@Column(name = "TRAINER_ID")
	private String trainerId;

	// bi-directional many-to-one association to Course
	@ManyToOne
	private Course course;

	// bi-directional many-to-one association to User
	@ManyToOne
	@JoinColumn(name = "USER_ID")
	private User user;

	private String expirationDate;

	private String status;
	@Column(nullable = false, columnDefinition = "int default 0")
	private int resendCount;

	public Enrol() {
		super();
	}

	public Enrol(EnrolModel enrolModel) {
		BeanUtils.copyProperties(enrolModel, this);
		Course course = new Course();
		course.setId(enrolModel.getCourseId());
		this.setCourse(course);
		User user = new User();
		user.setUserName(enrolModel.getUserId());
		this.setUser(user);
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCompleteDate() {
		return this.completeDate;
	}

	public void setCompleteDate(String completeDate) {
		this.completeDate = completeDate;
	}

	public String getCompletedLessons() {
		return this.completedLessons;
	}

	public void setCompletedLessons(String completedLessons) {
		this.completedLessons = completedLessons;
	}

	public String getDateAdded() {
		return this.dateAdded;
	}

	public void setDateAdded(String dateAdded) {
		this.dateAdded = dateAdded;
	}

	public String getLastModified() {
		return this.lastModified;
	}

	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}

	public Double getProgress() {
		return this.progress;
	}

	public void setProgress(Double progress) {
		this.progress = progress;
	}

	public String getResults() {
		return this.results;
	}

	public void setResults(String results) {
		this.results = results;
	}

	public String getTrainerId() {
		return this.trainerId;
	}

	public void setTrainerId(String trainerId) {
		this.trainerId = trainerId;
	}

	public Course getCourse() {
		return this.course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(String expirationDate) {
		this.expirationDate = expirationDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public int getResendCount() {
		return resendCount;
	}

	public void setResendCount(int resendCount) {
		this.resendCount = resendCount;
	}

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}






}