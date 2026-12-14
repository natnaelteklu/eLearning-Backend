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

import org.springframework.beans.BeanUtils;

import com.elearning.model.AttendanceModel;


/**
 * The persistent class for the ATTENDANCE database table.
 * 
 */
@Entity
@Table(name="ATTENDANCE")
@NamedQuery(name="Attendance.findAll", query="SELECT a FROM Attendance a")
public class Attendance implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="CLASS_DATE")
	private String classDate;

	@ManyToOne
	@JoinColumn(name="CLASS_ID")
	private LiveClass liveClass;

	@Column(name="CLASS_TIME")
	private String classTime;

	@Column(name="COURSE_ID")
	private long courseId;

	@Column(name="PARTICIPANT_ID")
	private String participantId;

	@Column(name="PARTICIPANT_STATUS")
	private String participantStatus;

	@Column(name="SESSION_RESULT")
	private String sessionResult;

	@Column(name="USER_ID")
	private String userId;

	public Attendance(AttendanceModel model) {
	BeanUtils.copyProperties(model, this);
	if(model.getClassId() != null) {
		LiveClass liveclass = new LiveClass();
		liveclass.setId(model.getClassId());
		this.setLiveClass(liveclass);
	}
	}

	
	public Attendance() {
		super();
	}



	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getClassDate() {
		return this.classDate;
	}

	public void setClassDate(String classDate) {
		this.classDate = classDate;
	}

	public LiveClass getLiveClass() {
		return liveClass;
	}

	public void setLiveClass(LiveClass liveClass) {
		this.liveClass = liveClass;
	}

	public String getClassTime() {
		return this.classTime;
	}

	public void setClassTime(String classTime) {
		this.classTime = classTime;
	}

	public long getCourseId() {
		return this.courseId;
	}

	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}

	public String getParticipantId() {
		return this.participantId;
	}

	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}

	public String getParticipantStatus() {
		return this.participantStatus;
	}

	public void setParticipantStatus(String participantStatus) {
		this.participantStatus = participantStatus;
	}

	public String getSessionResult() {
		return this.sessionResult;
	}

	public void setSessionResult(String sessionResult) {
		this.sessionResult = sessionResult;
	}

	public String getUserId() {
		return this.userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}