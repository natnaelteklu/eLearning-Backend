package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.Attendance;

public class AttendanceModel {

	private long id;
	private String classDate;
	private Long classId;
	private String classTitle;
	private String classTime;
	private long courseId;
	private String courseTitle;
	private String participantId;
	private String participantStatus;
	private String sessionResult;
	private String userId;
	
	public AttendanceModel(Attendance attendance) {
		BeanUtils.copyProperties(attendance, this);
		if(attendance.getLiveClass() != null) {
			this.classTitle = attendance.getLiveClass().getLiveClassTitle();
			this.courseTitle = attendance.getLiveClass().getCourse().getTitle();
		}
	}
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getClassDate() {
		return classDate;
	}
	public void setClassDate(String classDate) {
		this.classDate = classDate;
	}
	public Long getClassId() {
		return classId;
	}
	public void setClassId(Long classId) {
		this.classId = classId;
	}
	public String getClassTitle() {
		return classTitle;
	}
	public void setClassTitle(String classTitle) {
		this.classTitle = classTitle;
	}
	public String getClassTime() {
		return classTime;
	}
	public void setClassTime(String classTime) {
		this.classTime = classTime;
	}
	public long getCourseId() {
		return courseId;
	}
	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}
	public String getCourseTitle() {
		return courseTitle;
	}
	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}
	public String getParticipantId() {
		return participantId;
	}
	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}
	public String getParticipantStatus() {
		return participantStatus;
	}
	public void setParticipantStatus(String participantStatus) {
		this.participantStatus = participantStatus;
	}
	public String getSessionResult() {
		return sessionResult;
	}
	public void setSessionResult(String sessionResult) {
		this.sessionResult = sessionResult;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	
	
}
