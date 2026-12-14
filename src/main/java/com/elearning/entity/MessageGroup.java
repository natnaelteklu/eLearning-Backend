package com.elearning.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import org.springframework.beans.BeanUtils;

import com.elearning.model.MessageGroupModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * The persistent class for the MESSAGE_GROUP database table.
 * 
 */
@Entity
@Table(name="MESSAGE_GROUP")
@NamedQuery(name="MessageGroup.findAll", query="SELECT m FROM MessageGroup m")
public class MessageGroup implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="CREATED_DATE")
	private String createdDate;

	@Column(name="GROUP_DESCRIPTION")
	private String groupDescription;

	@Column(name="GROUP_IMAGE")
	private String groupImage;

	@Column(name="GROUP_NAME")
	private String groupName;

	//bi-directional many-to-one association to User
	@ManyToOne
	@JoinColumn(name="CREATED_BY")
	private User user;

	//bi-directional many-to-one association to UserChatgroup
	@JsonIgnore
	@OneToMany(mappedBy="messageGroup",cascade = {CascadeType.REMOVE})
	private List<UserChatgroup> userChatgroups;

	public MessageGroup() {
	}
	public MessageGroup(MessageGroupModel msgModel) {
		BeanUtils.copyProperties(msgModel, this);
	
		User user = new User();
		user.setUserName(msgModel.getCreatedBy());
		this.setUser(user);
	
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCreatedDate() {
		return this.createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getGroupDescription() {
		return this.groupDescription;
	}

	public void setGroupDescription(String groupDescription) {
		this.groupDescription = groupDescription;
	}

	public String getGroupImage() {
		return this.groupImage;
	}

	public void setGroupImage(String groupImage) {
		this.groupImage = groupImage;
	}

	public String getGroupName() {
		return this.groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<UserChatgroup> getUserChatgroups() {
		return this.userChatgroups;
	}

	public void setUserChatgroups(List<UserChatgroup> userChatgroups) {
		this.userChatgroups = userChatgroups;
	}

	public UserChatgroup addUserChatgroup(UserChatgroup userChatgroup) {
		getUserChatgroups().add(userChatgroup);
		userChatgroup.setMessageGroup(this);

		return userChatgroup;
	}

	public UserChatgroup removeUserChatgroup(UserChatgroup userChatgroup) {
		getUserChatgroups().remove(userChatgroup);
		userChatgroup.setMessageGroup(null);

		return userChatgroup;
	}

}