package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.UserLog;

public class UserLogModel {


	private long id;
	private String userId;
	private String dateTime;
	
	private String action;
	
	public UserLogModel() {
		super();
	}
	public UserLogModel(UserLog userLog) {
        BeanUtils.copyProperties(userLog, this);
        if (userLog.getUser() != null) {
           this.userId = userLog.getUser().getUserName();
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
	public String getDateTime() {
		return dateTime;
	}
	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	
	
}
