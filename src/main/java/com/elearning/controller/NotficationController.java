package com.elearning.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.elearning.entity.Notification;
import com.elearning.service.NotificationService;

@RestController
@CrossOrigin()
public class NotficationController {
 @Autowired
 private NotificationService notificationService;
 
 
 @PostMapping({"/submitNotification"})
 @PreAuthorize("hasRole('ADMIN')")
 public ResponseEntity<String> submitNotification (@RequestBody List<Notification> notification){

     notificationService.submitNotification(notification);
     return new ResponseEntity<>(HttpStatus.OK);
 }
 @GetMapping({"/getAllNotification/{userName}"})
 public List<Notification> getAllNotification(@PathVariable("userName") String username){

     return notificationService.getAllNotification(username);
 }
 @GetMapping({"/getSomeNotification/{userName}"})
 public List<Notification> getSomeNotification(@PathVariable("userName") String username){

     return notificationService.getSomeNotification(username);
 }

 
 @GetMapping({"/getCountUnseen/{userName}"})
 public Long getCountUnseen(@PathVariable("userName") String username){
     return notificationService.getCountUnseen(username);
 }
 
 @PutMapping("/setToSeen/{id}")
 public void setToSeen(@PathVariable("id") Long id,@RequestBody int notiStatus) {
		Notification checkExistance = notificationService.getNotificationById(id);
			checkExistance.setNotiStatus(notiStatus);
			notificationService.saveChange(checkExistance);	
 }
 @PutMapping("/setAllToSeen/{userName}")
 public void updateStatus(@PathVariable("userName") String userName,@RequestBody int notiStatus) {

		List<Notification> checkNotification = notificationService.getAllNotification(userName);
		for(int i=0; i<checkNotification.size(); i++) {

			checkNotification.get(i).setNotiStatus(notiStatus);
			notificationService.saveChange(checkNotification.get(i));
		}
		

 }
 @DeleteMapping("/deleteNotification/{id}")
 public ResponseEntity<String>  deleteNotification(@PathVariable("id") Long id) {
 	notificationService.deleteNotification(id);
	return new ResponseEntity<>(HttpStatus.OK);
 }
	
 
}
