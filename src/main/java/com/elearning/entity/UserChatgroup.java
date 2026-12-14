package com.elearning.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

import org.springframework.beans.BeanUtils;

import com.elearning.model.UserChatgroupModel;


/**
 * The persistent class for the USER_CHATGROUP database table.
 * 
 */
@Entity
@Table(name="USER_CHATGROUP")
@NamedQuery(name="UserChatgroup.findAll", query="SELECT u FROM UserChatgroup u")
public class UserChatgroup implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="ADDED_AT")
	private String addedAt;

	//bi-directional many-to-one association to MessageGroup
	@ManyToOne
	@JoinColumn(name="GROUP_ID")
	private MessageGroup messageGroup;

	//bi-directional many-to-one association to User
	@ManyToOne
	@JoinColumn(name="USER_ID")
	private User user;

	public UserChatgroup() {
		super();
	}
	public UserChatgroup(UserChatgroupModel userModel) {
		BeanUtils.copyProperties(userModel, this);
		MessageGroup group = new MessageGroup();
		group.setId(userModel.getGroupId());
		this.setMessageGroup(group);
		User user = new User();
		user.setUserName(userModel.getUserId());
		this.setUser(user);
	}
	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getAddedAt() {
		return this.addedAt;
	}

	public void setAddedAt(String addedAt) {
		this.addedAt = addedAt;
	}

	public MessageGroup getMessageGroup() {
		return this.messageGroup;
	}

	public void setMessageGroup(MessageGroup messageGroup) {
		this.messageGroup = messageGroup;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}

}