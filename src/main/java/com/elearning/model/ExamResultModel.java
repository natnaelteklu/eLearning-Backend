package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.ExamResult;

public class ExamResultModel {

	private long id;
	private String userId;
	private long courseId;
	private long examId;
	private String result;

	private String phoneNumber;
	private String branchName;
	private String district;
	private String userFullName;
	private String userImage;

	private int totalQuestions;
	private int noOfAttempts;
	private String courseTitle;
	private String lessonTitle;
	private String empId;
	private String profession;

	private String condition;
	private int allowedAttempts;

	public ExamResultModel() {
		super();
	}

	public ExamResultModel(ExamResult examResult) {
		BeanUtils.copyProperties(examResult, this);

		try {

			double average = (Double.parseDouble(examResult.getResult()) / examResult.getTotalQuestions()) * 100;
			if (average >= 50) {
				this.condition = "Passed";
			} else {
				this.condition = "Failed";
			}

		} catch (Exception e) {

		}

		if (examResult.getCourse() != null) {
			this.courseId = examResult.getCourse().getId();
			this.courseTitle = examResult.getCourse().getTitle();
		}
		if (examResult.getUser() != null) {
			this.userId = examResult.getUser().getUserName();
			this.userFullName = examResult.getUser().getUserFirstName() + " " + examResult.getUser().getUserMiddleName()
					+ " " + examResult.getUser().getUserLastName();
			this.userImage = examResult.getUser().getUserImage();
			this.phoneNumber = examResult.getUser().getUserPhone();
			this.branchName = examResult.getUser().getUserBranch();
			this.district = examResult.getUser().getUserDistrict();
			this.empId = examResult.getUser().getEmployeeId();
			this.profession = examResult.getUser().getUserProfession();
		}
		if (examResult.getLesson() != null) {
			this.examId = examResult.getLesson().getId();
			this.lessonTitle = examResult.getLesson().getLessonTitle();
		}
	}

	public Long getId() {
		return id;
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

	public long getExamId() {
		return examId;
	}

	public void setExamId(long examId) {
		this.examId = examId;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public int getTotalQuestions() {
		return totalQuestions;
	}

	public void setTotalQuestions(int totalQuestions) {
		this.totalQuestions = totalQuestions;
	}

	public int getNoOfAttempts() {
		return noOfAttempts;
	}

	public void setNoOfAttempts(int noOfAttempts) {
		this.noOfAttempts = noOfAttempts;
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

	public String getUserFullName() {
		return userFullName;
	}

	public void setUserFullName(String userFullName) {
		this.userFullName = userFullName;
	}

	public String getUserImage() {
		return userImage;
	}

	public void setUserImage(String userImage) {
		this.userImage = userImage;
	}

	public String getCourseTitle() {
		return courseTitle;
	}

	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}

	public String getLessonTitle() {
		return lessonTitle;
	}

	public void setLessonTitle(String lessonTitle) {
		this.lessonTitle = lessonTitle;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getCondition() {
		return condition;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}

	public String getProfession() {
		return profession;
	}

	public void setProfession(String profession) {
		this.profession = profession;
	}

	public int getAllowedAttempts() {
		return allowedAttempts;
	}

	public void setAllowedAttempts(int allowedAttempts) {
		this.allowedAttempts = allowedAttempts;
	}

}
