package com.elearning.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.elearning.dao.MessageDao;
import com.elearning.dao.MessageGroupDao;
import com.elearning.dao.NotificationDao;
import com.elearning.dao.UserChatGroupDao;
import com.elearning.entity.MessageGroup;
import com.elearning.entity.Notification;
import com.elearning.entity.UserChatgroup;
import com.elearning.model.MessageGroupModel;
import com.elearning.model.UserChatgroupModel;

@Service
public class GroupMessageService {

	@Autowired
	private MessageGroupDao groupmsgDao;
	
	@Autowired
	private UserChatGroupDao usrChatDao;
	
	@Autowired
	private MessageDao messageDao;
	
	@Autowired
	private NotificationDao notificationDao;
	
	public MessageGroup createGroup(MessageGroupModel msgGroup) {
		MessageGroup mesgGroupAdd = new MessageGroup(msgGroup);
		return groupmsgDao.save(mesgGroupAdd);
	}
	
    public String deleteGroup(Long id) {
		groupmsgDao.deleteById(id);
		String deleteId = String.valueOf(id);
		messageDao.deleteByreceiverId(deleteId);
		return "Deleted";
	}
    
    public List<MessageGroupModel> getBycreatedBy(String userId) {
		   List<MessageGroup> groups = groupmsgDao.getByuser_UserName(userId);
			List<MessageGroupModel> models = new ArrayList<>();
			for(MessageGroup group:groups) {
				MessageGroupModel model = new MessageGroupModel(group);
				models.add(model);
			}
			return models;
 
	}
    public MessageGroupModel getGroupDataById(Long id) {
    	MessageGroup group = groupmsgDao.findByid(id);
    	if(group != null) {
    	MessageGroupModel model = new MessageGroupModel(group);
    	return model;
    	}
    	return null;
	}
    
	public ResponseEntity<String>  addUserToGroup(UserChatgroupModel addtoGroup) {
		UserChatgroup checkUser = usrChatDao.findByuserIdAndgroupId(addtoGroup.getUserId(),addtoGroup.getGroupId()); 
     	Notification notify = new Notification();
     	String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		if(checkUser==null) {
		MessageGroup group = groupmsgDao.findByid(addtoGroup.getGroupId());
		notify.setContent("You have been added to group chat named "+group.getGroupName()+ "!");
		notify.setDateAdded(timeStamp);
		notify.setNotiStatus(0);
		notify.setNotiType("success");
		notify.setUserId(addtoGroup.getUserId());
		notificationDao.save(notify);
		UserChatgroup userAdd = new UserChatgroup(addtoGroup);
		usrChatDao.save(userAdd);
		return new ResponseEntity<>(HttpStatus.OK);		
		}
		return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}
	
    public UserChatgroup deleteUserfromGroup(UserChatgroup deletefromGroup) {
		usrChatDao.delete(deletefromGroup);
		return null;
	}

	public List<UserChatgroupModel> getUserAddedGroup(String userId) {
		
		   List<UserChatgroup> groups = usrChatDao.findByuser_UserName(userId);
			List<UserChatgroupModel> models = new ArrayList<>();
			for(UserChatgroup group:groups) {
				UserChatgroupModel model = new UserChatgroupModel(group);
				models.add(model);
			}
			return models;
	}

	public ResponseEntity<String> leaveGroup(String userId,Long groupId) {
		usrChatDao.deleteByuser_UserNameAndMessageGroup_Id(userId,groupId);
		return new ResponseEntity<>(HttpStatus.OK);
	}
}
