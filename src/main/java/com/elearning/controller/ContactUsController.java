package com.elearning.controller;

import java.io.UnsupportedEncodingException;
import java.util.List;

import jakarta.mail.MessagingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.elearning.entity.ContactUs;
import com.elearning.service.ContactUsService;

@RestController
@CrossOrigin()
public class ContactUsController {
	@Autowired
	ContactUsService service;

	@PostMapping("/addContactUsMsg")
	public ContactUs saveMessage(@RequestBody ContactUs message) {
		return service.contactUsMessage(message);

	}

	@GetMapping("/getPosts")
	public List<ContactUs> getPosts() {
		return service.getPosts();
	}

	@DeleteMapping("/deletePost/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String deletePost(@PathVariable Long id) {
		return service.deletePost(id);
	}

	@PostMapping("/sendReplayToContact/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ContactUs sendReplayToContact(@RequestParam(name = "userEmail") String email,
			@RequestParam(name = "subject") String subject, @RequestParam(name = "replayMsg") String replayMsg,
			@PathVariable("id") int id) {
		try {
			service.sendReplay(email, subject, replayMsg);

		} catch (UnsupportedEncodingException | MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

	}

	@PutMapping("/ReplayStatusChange/{id}")
	public ContactUs ReplayStatusChange(@PathVariable("id") Long id, @RequestBody String status) {
		ContactUs newStatus = service.findById(id);
		newStatus.setReplyStatus(status);
		return service.contactUsMessage(newStatus);

	}
}
