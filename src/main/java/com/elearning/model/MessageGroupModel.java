package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.MessageGroup;

public class MessageGroupModel {

	private long id;
	private String groupName;
	private String groupDescription;
	private String groupImage;
	private String createdBy;
	private String createdDate;
	
	public MessageGroupModel() {
		super();
		}
	
	public MessageGroupModel(MessageGroup messageGroup) {
        BeanUtils.copyProperties(messageGroup, this);
        if (messageGroup.getUser() != null) {
           this.createdBy =messageGroup.getUser().getUserName();
        }
    }
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getGroupName() {
		return groupName;
	}
	
	public String getGroupDescription() {
		return groupDescription;
	}
	public void setGroupDescription(String groupDescription) {
		this.groupDescription = groupDescription;
	}
	public String getGroupImage() {
		return groupImage;
	}
	public void setGroupImage(String groupImage) {
		this.groupImage = groupImage;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	
	
	
}
