package com.elearning.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import org.springframework.beans.BeanUtils;

import com.elearning.model.LiveClassModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
/**
 * The persistent class for the LIVECLASS database table.
 * 
 */
@Entity
@Table(name="LIVECLASS")
@NamedQuery(name="LiveClass.findAll", query="SELECT l FROM LiveClass l")
public class LiveClass implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="DATE_ADDED")
	private String dateAdded;

	@Column(name="LIVE_CLASS_DATE")
	private String liveClassDate;

	@Column(name="LIVE_CLASS_NOTE")
	private String liveClassNote;

	@Column(name="LIVE_CLASS_TIME")
	private String liveClassTime;

	@Column(name="LIVE_CLASS_TITLE")
	private String liveClassTitle;

	@Column(name="MEETING_ID")
	private String meetingId;

	@Column(name="METTING_PASSWORD")
	private String mettingPassword;

	//bi-directional many-to-one association to Course
	@ManyToOne
	private Course course;
	
	@JsonIgnore
	@OneToMany(mappedBy="liveClass",cascade = {CascadeType.REMOVE})
	private List<Attendance> attendances;

	public LiveClass() {
	}
	public LiveClass(LiveClassModel liveModel) {
		BeanUtils.copyProperties(liveModel, this);
		Course course = new Course();
		course.setId(liveModel.getCourseId());
		this.setCourse(course);

	}
	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDateAdded() {
		return this.dateAdded;
	}

	public void setDateAdded(String dateAdded) {
		this.dateAdded = dateAdded;
	}

	public String getLiveClassDate() {
		return this.liveClassDate;
	}

	public void setLiveClassDate(String liveClassDate) {
		this.liveClassDate = liveClassDate;
	}

	public String getLiveClassNote() {
		return this.liveClassNote;
	}

	public void setLiveClassNote(String liveClassNote) {
		this.liveClassNote = liveClassNote;
	}

	public String getLiveClassTime() {
		return this.liveClassTime;
	}

	public void setLiveClassTime(String liveClassTime) {
		this.liveClassTime = liveClassTime;
	}

	public String getLiveClassTitle() {
		return this.liveClassTitle;
	}

	public void setLiveClassTitle(String liveClassTitle) {
		this.liveClassTitle = liveClassTitle;
	}

	public String getMeetingId() {
		return this.meetingId;
	}

	public void setMeetingId(String meetingId) {
		this.meetingId = meetingId;
	}

	public String getMettingPassword() {
		return this.mettingPassword;
	}

	public void setMettingPassword(String mettingPassword) {
		this.mettingPassword = mettingPassword;
	}

	public Course getCourse() {
		return this.course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

}