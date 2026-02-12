package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.Enrol;

public class EnrolModel {
	private long id;
	private String userId;
	private String userFullName;
	private String userImage;
	private long courseId;
	private String trainerId;
	private String lastModified;
	private String dateAdded;
	private String completedLessons;
	private String results;
	private String  score;
	private Double progress;
	private String completeDate;
	private String courseTitle;

	private String phoneNumber;
	private String branchName;
	private String district;
	private String profession;

	private String expirationDate;
	private String status;
	
	private int resendCount;
	
	private String courseStatus;

	public EnrolModel() {
		super();
	}

	public EnrolModel(Enrol enrol) {
		BeanUtils.copyProperties(enrol, this);
		if (enrol.getCourse() != null) {
			this.courseId = enrol.getCourse().getId();
			this.courseTitle = enrol.getCourse().getTitle();
			this.courseStatus = enrol.getCourse().getStatus();
		}
		if (enrol.getUser() != null) {
			this.userId = enrol.getUser().getUserName();
			this.userFullName = enrol.getUser().getUserFirstName() + " " + enrol.getUser().getUserMiddleName() + " "
					+ enrol.getUser().getUserLastName();
			this.userImage = enrol.getUser().getUserImage();
			this.phoneNumber = enrol.getUser().getUserPhone();
			this.branchName = enrol.getUser().getUserBranch();
			this.district = enrol.getUser().getUserDistrict();
			this.profession = enrol.getUser().getUserProfession();
		}
	}

	public Long getId() {
		return id;
	}

	public int getResendCount() {
		return resendCount;
	}

	public void setResendCount(int resendCount) {
		this.resendCount = resendCount;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public long getCourseId() {
		return courseId;
	}

	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}

	public String getTrainerId() {
		return trainerId;
	}

	public void setTrainerId(String trainerId) {
		this.trainerId = trainerId;
	}

	public String getLastModified() {
		return lastModified;
	}

	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}

	public String getCourseStatus() {
		return courseStatus;
	}

	public void setCourseStatus(String courseStatus) {
		this.courseStatus = courseStatus;
	}

	public String getDateAdded() {
		return dateAdded;
	}

	public void setDateAdded(String dateAdded) {
		this.dateAdded = dateAdded;
	}

	public Double getProgress() {
		return progress;
	}

	public void setProgress(Double progressInt) {
		this.progress = progressInt;
	}

	public String getCompletedLessons() {
		return completedLessons;
	}

	public void setCompletedLessons(String completedLessons) {
		this.completedLessons = completedLessons;
	}

	public String getResults() {
		return results;
	}

	public void setResults(String results) {
		this.results = results;
	}

	public String getCompleteDate() {
		return completeDate;
	}

	public void setCompleteDate(String completeDate) {
		this.completeDate = completeDate;
	}

	public String getUserFullName() {
		return userFullName;
	}

	public void setUserFullName(String userFullName) {
		this.userFullName = userFullName;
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

	public String getUserImage() {
		return userImage;
	}

	public void setUserImage(String userImage) {
		this.userImage = userImage;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getProfession() {
		return profession;
	}

	public void setProfession(String profession) {
		this.profession = profession;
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

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}




	
	

}
