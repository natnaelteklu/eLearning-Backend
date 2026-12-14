package com.elearning.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQuery;

/**
 * The persistent class for the NOTIFICATION database table.
 * 
 */
@Entity
@NamedQuery(name="Notification.findAll", query="SELECT n FROM Notification n")
public class Notification implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Lob
	private String content;

	@Column(name="DATE_ADDED")
	private String dateAdded;

	@Column(name="NOTI_STATUS")
	private int notiStatus;

	@Column(name="NOTI_TYPE")
	private String notiType;

	@Column(name="USER_ID")
	private String userId;

	public Notification() {
	}
	

	public Notification(String content, String dateAdded, int notiStatus, String notiType, String userId) {
		super();
		this.content = content;
		this.dateAdded = dateAdded;
		this.notiStatus = notiStatus;
		this.notiType = notiType;
		this.userId = userId;
	}


	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getContent() {
		return this.content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getDateAdded() {
		return this.dateAdded;
	}

	public void setDateAdded(String dateAdded) {
		this.dateAdded = dateAdded;
	}

	public int getNotiStatus() {
		return this.notiStatus;
	}

	public void setNotiStatus(int notiStatus) {
		this.notiStatus = notiStatus;
	}

	public String getNotiType() {
		return this.notiType;
	}

	public void setNotiType(String notiType) {
		this.notiType = notiType;
	}

	public String getUserId() {
		return this.userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}