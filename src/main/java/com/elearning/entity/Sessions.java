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
 * The persistent class for the SESSIONS database table.
 * 
 */
@Entity
@Table(name="SESSIONS")
@NamedQuery(name="Sessions.findAll", query="SELECT s FROM Sessions s")
public class Sessions implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="IP_ADDRESS")
	private String ipAddress;

	@Column(name="LOGGED_OUT_AT")
	private String loggedOutAt;

	@Column(name="LOGGEDIN_DATE")
	private String loggedinDate;

	@Column(name="LOGGEDIN_TIME")
	private String loggedinTime;

	@Lob
	@Column(name="SESSION_DURATION")
	private String sessionDuration;

	@Column(name="SESSION_EXPIRES_AT")
	private String sessionExpiresAt;

	@Column(name="USER_ID")
	private String userId;

	public Sessions() {
	}

	

	public long getId() {
		return id;
	}



	public void setId(long id) {
		this.id = id;
	}



	public String getIpAddress() {
		return this.ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getLoggedOutAt() {
		return this.loggedOutAt;
	}

	public void setLoggedOutAt(String loggedOutAt) {
		this.loggedOutAt = loggedOutAt;
	}

	public String getLoggedinDate() {
		return this.loggedinDate;
	}

	public void setLoggedinDate(String loggedinDate) {
		this.loggedinDate = loggedinDate;
	}

	public String getLoggedinTime() {
		return this.loggedinTime;
	}

	public void setLoggedinTime(String loggedinTime) {
		this.loggedinTime = loggedinTime;
	}

	public String getSessionDuration() {
		return this.sessionDuration;
	}

	public void setSessionDuration(String sessionDuration) {
		this.sessionDuration = sessionDuration;
	}

	public String getSessionExpiresAt() {
		return this.sessionExpiresAt;
	}

	public void setSessionExpiresAt(String sessionExpiresAt) {
		this.sessionExpiresAt = sessionExpiresAt;
	}

	public String getUserId() {
		return this.userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}