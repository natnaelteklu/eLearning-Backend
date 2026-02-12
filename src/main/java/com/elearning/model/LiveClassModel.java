package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.LiveClass;

public class LiveClassModel {

	private long id;
	private long courseId;
    private String liveClassDate;
	private String liveClassTime;
	private String liveClassNote;
    private String meetingId;
	private String mettingPassword;
	private String dateAdded;
	private String liveClassTitle;
	private String courseTitle;
	
	public LiveClassModel() {
		super();
		}
	
	public LiveClassModel(LiveClass liveClass) {
        BeanUtils.copyProperties(liveClass, this);
        if (liveClass.getCourse() != null) {
           this.courseId =liveClass.getCourse().getId();
           this.courseTitle =liveClass.getCourse().getTitle();
        }
  
  
    }
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public long getCourseId() {
		return courseId;
	}
	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}
	public String getLiveClassDate() {
		return liveClassDate;
	}
	public void setLiveClassDate(String liveClassDate) {
		this.liveClassDate = liveClassDate;
	}
	public String getLiveClassTime() {
		return liveClassTime;
	}
	public void setLiveClassTime(String liveClassTime) {
		this.liveClassTime = liveClassTime;
	}
	public String getLiveClassNote() {
		return liveClassNote;
	}
	public void setLiveClassNote(String liveClassNote) {
		this.liveClassNote = liveClassNote;
	}
	public String getMeetingId() {
		return meetingId;
	}
	public void setMeetingId(String meetingId) {
		this.meetingId = meetingId;
	}
	public String getMettingPassword() {
		return mettingPassword;
	}
	public void setMettingPassword(String mettingPassword) {
		this.mettingPassword = mettingPassword;
	}
	public String getDateAdded() {
		return dateAdded;
	}
	public void setDateAdded(String dateAdded) {
		this.dateAdded = dateAdded;
	}

	public void setLiveClassTitle(String liveClassTitle) {
		this.liveClassTitle = liveClassTitle;
	}
	public String getLiveClassTitle() {
		return liveClassTitle;
	}
	
}
