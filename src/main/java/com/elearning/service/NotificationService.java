package com.elearning.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.NotificationDao;
import com.elearning.entity.Notification;


@Service
public class NotificationService {
	 @Autowired
	 private NotificationDao notificationDao;

	public List<Notification>  getAllNotification(String username) {
		return notificationDao.getByUserId(username);
	}
	

	public void submitNotification(List<Notification> notification) {
		notificationDao.saveAll(notification);
		
	}

	public Long getCountUnseen(String username) {
		return notificationDao.getCountUnseen(username);
	}

	
	
	public Notification saveChange(Notification checkExistance) {
		return notificationDao.save(checkExistance);
		
	}

	public Notification getNotificationById(Long id) {
		
		return notificationDao.getById(id);
	}


	public List<Notification> getSomeNotification(String username) {
	
		return notificationDao.getSomeByUserId(username);
	}

	public void deleteNotification(Long id) {
		notificationDao.deleteById(id);
	}











}
