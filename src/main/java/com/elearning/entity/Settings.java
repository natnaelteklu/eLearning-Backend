package com.elearning.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;


/**
 * The persistent class for the SETTINGS database table.
 * 
 */
@Entity
@Table(name="SETTINGS")
@NamedQuery(name="Settings.findAll", query="SELECT s FROM Settings s")
public class Settings implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String address;

	private String email;

	@Column(name="LAST_MODIFIED")
	private String lastModified;

	private String logo;

	@Lob
	private String mission;

	@Column(name="PAGE_TITLE")
	private String pageTitle;

	private String phone;

	@Column(name="SLIDER_IMAGE1")
	private String sliderImage1;

	@Column(name="SLIDER_IMAGE2")
	private String sliderImage2;

	@Column(name="SLIDER_IMAGE3")
	private String sliderImage3;

	@Lob
	@Column(name="SOCIAL_LINKS")
	private String socialLinks;

	@Lob
	@Column(name="SYSTEM_INFO")
	private String systemInfo;

	@Lob
	private String vission;
	
	private String adminManual;
	private String trainerManual;
	private String traineeManual;

	public Settings() {
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLastModified() {
		return this.lastModified;
	}

	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}

	public String getLogo() {
		return this.logo;
	}

	public void setLogo(String logo) {
		this.logo = logo;
	}

	public String getMission() {
		return this.mission;
	}

	public void setMission(String mission) {
		this.mission = mission;
	}

	public String getPageTitle() {
		return this.pageTitle;
	}

	public void setPageTitle(String pageTitle) {
		this.pageTitle = pageTitle;
	}

	public String getPhone() {
		return this.phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getSliderImage1() {
		return this.sliderImage1;
	}

	public void setSliderImage1(String sliderImage1) {
		this.sliderImage1 = sliderImage1;
	}

	public String getSliderImage2() {
		return this.sliderImage2;
	}

	public void setSliderImage2(String sliderImage2) {
		this.sliderImage2 = sliderImage2;
	}

	public String getSliderImage3() {
		return this.sliderImage3;
	}

	public void setSliderImage3(String sliderImage3) {
		this.sliderImage3 = sliderImage3;
	}

	public String getSocialLinks() {
		return this.socialLinks;
	}

	public void setSocialLinks(String socialLinks) {
		this.socialLinks = socialLinks;
	}

	public String getSystemInfo() {
		return this.systemInfo;
	}

	public void setSystemInfo(String systemInfo) {
		this.systemInfo = systemInfo;
	}

	public String getVission() {
		return this.vission;
	}

	public void setVission(String vission) {
		this.vission = vission;
	}

	public String getAdminManual() {
		return adminManual;
	}

	public void setAdminManual(String adminManual) {
		this.adminManual = adminManual;
	}

	public String getTrainerManual() {
		return trainerManual;
	}

	public void setTrainerManual(String trainerManual) {
		this.trainerManual = trainerManual;
	}

	public String getTraineeManual() {
		return traineeManual;
	}

	public void setTraineeManual(String traineeManual) {
		this.traineeManual = traineeManual;
	}

}