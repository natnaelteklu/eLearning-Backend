package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.Certificate;

public class CertificateModel {

	private long id;
	private String certificateId;
	private String complationDate;
	private String expiryDate;
	private String grade;
	private String title;
	
	private String userName;
	private String fullName;
	private String profession;
	private String branch;
	private String district;
	private String phone;
	private String gender;
	
	
	
	
	public CertificateModel(Certificate certificate) {
		BeanUtils.copyProperties(certificate, this);
		
		if(certificate.getUser() != null) {
			this.userName = certificate.getUser().getUserName();
			this.fullName = certificate.getUser().getUserFirstName() + " " + certificate.getUser().getUserMiddleName()
					+ " "+certificate.getUser().getUserLastName();
			this.profession = certificate.getUser().getUserProfession();
			this.branch = certificate.getUser().getUserBranch();
			this.district = certificate.getUser().getUserDistrict();
			this.phone = certificate.getUser().getUserPhone();
			this.gender = certificate.getUser().getUserGender();
		}
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getCertificateId() {
		return certificateId;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public void setCertificateId(String certificateId) {
		this.certificateId = certificateId;
	}
	public String getComplationDate() {
		return complationDate;
	}
	public void setComplationDate(String complationDate) {
		this.complationDate = complationDate;
	}
	public String getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getProfession() {
		return profession;
	}
	public void setProfession(String profession) {
		this.profession = profession;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
}
