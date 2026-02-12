package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.Lesson;

public class LessonModel {

	private long id;

    private String lessonTitle;
	private String duration;
	private long courseId;
	private long sectionId;
	private String videoType;
	private String videoUrl;
	private String dateAdded;
	private String lastModified;
	private String lessonType;
	private String attachment;
	
	private String summary;
	
	private String orders;
	private String sectionTitle;
	private String courseTitle;

	public LessonModel() {
		super();
		}
	public LessonModel(Lesson lesson) {
        BeanUtils.copyProperties(lesson, this);
        if (lesson.getCourse() != null) {
           this.courseId =lesson.getCourse().getId();
           this.courseTitle =lesson.getCourse().getTitle();
        }
        if (lesson.getSection() != null) {
            this.sectionId =lesson.getSection().getId();
            this.sectionTitle =lesson.getSection().getTitle();
         }
  
    }
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getLessonTitle() {
		return lessonTitle;
	}
	public void setLessonTitle(String lessonTitle) {
		this.lessonTitle = lessonTitle;
	}
	public String getSectionTitle() {
		return sectionTitle;
	}
	public void setSectionTitle(String sectionTitle) {
		this.sectionTitle = sectionTitle;
	}
	public String getCourseTitle() {
		return courseTitle;
	}
	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public long getCourseId() {
		return courseId;
	}
	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}
	public long getSectionId() {
		return sectionId;
	}
	public void setSectionId(long sectionId) {
		this.sectionId = sectionId;
	}
	public String getVideoType() {
		return videoType;
	}
	public void setVideoType(String videoType) {
		this.videoType = videoType;
	}
	public String getVideoUrl() {
		return videoUrl;
	}
	public void setVideoUrl(String videoUrl) {
		this.videoUrl = videoUrl;
	}
	public String getDateAdded() {
		return dateAdded;
	}
	public void setDateAdded(String dateAdded) {
		this.dateAdded = dateAdded;
	}
	public String getLastModified() {
		return lastModified;
	}
	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}
	public String getLessonType() {
		return lessonType;
	}
	public void setLessonType(String lessonType) {
		this.lessonType = lessonType;
	}
	public String getAttachment() {
		return attachment;
	}
	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public String getOrders() {
		return orders;
	}
	public void setOrders(String orders) {
		this.orders = orders;
	}

}
