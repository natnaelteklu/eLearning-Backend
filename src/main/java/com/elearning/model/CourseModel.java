package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.Course;

public class CourseModel {

	private long id;
	private String title;
	private String shortDescription;

	private String description;

	private String outcomes;
	
	private String language;
	private int categoryId;
	
	private String requirements;
	
	private String courseProviderOption;
	private String level;
	
	private String userId;
	private String trainerFirstName;
	private String trainerMiddleName;
	private String trainerLastName;
	private String trainerImage;
	private String trainerProfession;
	private String trainerBiography;
	private String gradingVisibility;
	private String thumbnail;
	private String videoUrl;
	private String dateAdded;
	private String lastModified;
	private String status;
	private String metaKeywords;
	private String preCourse;
	private String isFreeCourse;
	private String targetGroup;
	private String startDate;
	private String endDate;
	private String venue;
	
	private String catTitle;
	
	private int totalLessons;
	private int totalSections;
	private int totalEnrolment;
	private long timelineInDays;
	
	public CourseModel() {
		super();
		}
	public CourseModel(Course course) {
        BeanUtils.copyProperties(course, this);
        if (course.getCategory() != null) {
           this.categoryId =course.getCategory().getId();
           this.catTitle = course.getCategory().getCatTitle();
        }
        if(course.getEnrols() != null) {
        	this.totalEnrolment = course.getEnrols().size();
        }
        if(course.getLessons() != null) {
        	this.totalLessons = course.getLessons().size();
        }
        if(course.getSections() != null) {
        	this.totalSections = course.getSections().size();
        }
        if (course.getUser() != null) {
            this.userId =course.getUser().getUserName();
            this.trainerFirstName = course.getUser().getUserFirstName();
            this.trainerImage = course.getUser().getUserImage();
            this.trainerMiddleName = course.getUser().getUserMiddleName();
            this.trainerLastName = course.getUser().getUserLastName();    
            this.trainerProfession = course.getUser().getUserProfession();
            this.trainerBiography = course.getUser().getUserBiography();
         }
    }
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getShortDescription() {
		return shortDescription;
	}
	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getOutcomes() {
		return outcomes;
	}
	public void setOutcomes(String outcomes) {
		this.outcomes = outcomes;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	
	public String getCatTitle() {
		return catTitle;
	}
	public void setCatTitle(String catTitle) {
		this.catTitle = catTitle;
	}
	public String getRequirements() {
		return requirements;
	}
	public void setRequirements(String requirements) {
		this.requirements = requirements;
	}

	public String getCourseProviderOption() {
		return courseProviderOption;
	}
	public void setCourseProviderOption(String courseProviderOption) {
		this.courseProviderOption = courseProviderOption;
	}

	public String getLevel() {
		return level;
	}
	public void setLevel(String level) {
		this.level = level;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getThumbnail() {
		return thumbnail;
	}
	public void setThumbnail(String thumbnail) {
		this.thumbnail = thumbnail;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	public String getIsFreeCourse() {
		return isFreeCourse;
	}
	public void setIsFreeCourse(String isFreeCourse) {
		this.isFreeCourse = isFreeCourse;
	}
	public String getMetaKeywords() {
		return metaKeywords;
	}
	public void setMetaKeywords(String metaKeywords) {
		this.metaKeywords = metaKeywords;
	}
	public String getPreCourse() {
		return preCourse;
	}
	public void setPreCourse(String preCourse) {
		this.preCourse = preCourse;
	}
	public String getTargetGroup() {
		return targetGroup;
	}
	public void setTargetGroup(String targetGroup) {
		this.targetGroup = targetGroup;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public String getVenue() {
		return venue;
	}
	public void setVenue(String venue) {
		this.venue = venue;
	}
	public long getTotalLessons() {
		return totalLessons;
	}
	public void setTotalLessons(int totalLessons) {
		this.totalLessons = totalLessons;
	}
	public long getTotalSections() {
		return totalSections;
	}
	public void setTotalSections(int totalSections) {
		this.totalSections = totalSections;
	}
	public int getTotalEnrolment() {
		return totalEnrolment;
	}
	public void setTotalEnrolment(int totalEnrolment) {
		this.totalEnrolment = totalEnrolment;
	}
	public String getTrainerFirstName() {
		return trainerFirstName;
	}
	public void setTrainerFirstName(String trainerFirstName) {
		this.trainerFirstName = trainerFirstName;
	}
	public String getTrainerMiddleName() {
		return trainerMiddleName;
	}
	public void setTrainerMiddleName(String trainerMiddleName) {
		this.trainerMiddleName = trainerMiddleName;
	}
	public String getTrainerLastName() {
		return trainerLastName;
	}
	public void setTrainerLastName(String trainerLastName) {
		this.trainerLastName = trainerLastName;
	}
	public String getTrainerImage() {
		return trainerImage;
	}
	public void setTrainerImage(String trainerImage) {
		this.trainerImage = trainerImage;
	}
	public String getTrainerProfession() {
		return trainerProfession;
	}
	public void setTrainerProfession(String trainerProfession) {
		this.trainerProfession = trainerProfession;
	}
	public String getTrainerBiography() {
		return trainerBiography;
	}
	public void setTrainerBiography(String trainerBiography) {
		this.trainerBiography = trainerBiography;
	}
	public long getTimelineInDays() {
		return timelineInDays;
	}
	public void setTimelineInDays(long timelineInDays) {
		this.timelineInDays = timelineInDays;
	}
	public String getGradingVisibility() {
		return gradingVisibility;
	}
	public void setGradingVisibility(String gradingVisibility) {
		this.gradingVisibility = gradingVisibility;
	}

	
}