package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.UserChatgroup;

public class UserChatgroupModel {


	private long id;
	private String userId;
	private long groupId;
	private String addedAt;
	
	
	public UserChatgroupModel(UserChatgroup userChatgroup) {
        BeanUtils.copyProperties(userChatgroup, this);
        if (userChatgroup.getUser() != null) {
           this.userId = userChatgroup.getUser().getUserName();
        }
        if (userChatgroup.getMessageGroup() != null) {
            this.groupId = userChatgroup.getMessageGroup().getId();
         }
      
    }
	public UserChatgroupModel() {
		super();
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public long getGroupId() {
		return groupId;
	}
	public void setGroupId(long groupId) {
		this.groupId = groupId;
	}
	public String getAddedAt() {
		return addedAt;
	}
	public void setAddedAt(String addedAt) {
		this.addedAt = addedAt;
	}
	
	
	
}
