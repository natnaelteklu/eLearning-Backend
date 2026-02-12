package com.elearning.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.MessageDao;
import com.elearning.dao.MessageDao.ContactUserName;
import com.elearning.dao.MessageDao.GroupUser;
import com.elearning.dao.MessageDao.LastMessage;
import com.elearning.dao.MessageDao.UnreadMessage;
import com.elearning.entity.Message;

@Service
public class MessageService {
	@Autowired
	private MessageDao messageDao;

	public Message sendMessage(Message message) {
	     message.setMessageStatus(0);
		return messageDao.save(message);
	}

	public List<Message> getMessage(String username, String receiver) {
		return messageDao.getMessage(username,receiver);
	}
	public LastMessage getLastMessage(String username, String receiver) {
		return messageDao.getLastMessage(username,receiver);
		
	}
	public List<ContactUserName> getUserContactUsername(String username) {
		
		return messageDao.getUserContactUsername(username);
	}
	
	public List<GroupUser> getUserGroupSenderUsername(String groupId) {
		return messageDao.getUserGroupSenderUsername(groupId);
	}

	public List<Message> getGroupMessage(String groupId) {
		// TODO Auto-generated method stub
		return messageDao.getGroupMessage(groupId);
		
	}


	public UnreadMessage getCountUnread(String username, String receiver) {
		return messageDao.getUnreadMessage(username,receiver);
	}
	
	public Message saveChange(Message checkReceiver) {
		return messageDao.save(checkReceiver);
	}

	public Long getCountAllMessages(String username) {
		// TODO Auto-generated method stub
		return messageDao.getCountAllMessages(username);
	}

	public String sendFileMessage(Message messageData) {
		messageData.setMessageStatus(0);
		messageDao.save(messageData);
		 return "saved";
		
	}

	public Message getBycontent(String filename) {
		
		return messageDao.findBymessageContent(filename);
	}

	public void deleteMessageById(Long id) {	
		messageDao.deleteById(id);
	}

	
}

