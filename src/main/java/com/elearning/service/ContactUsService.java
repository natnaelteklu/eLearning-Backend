package com.elearning.service;

import java.io.UnsupportedEncodingException;
import java.util.List;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.elearning.dao.ContactUsDao;
import com.elearning.entity.ContactUs;

@Service
public class ContactUsService {
	@Autowired
	ContactUsDao contactUsDao;

	@Autowired
	private JavaMailSender mailSender;

	public ContactUs contactUsMessage(ContactUs message) {

		return contactUsDao.save(message);
	}

	public List<ContactUs> getPosts() {

		return contactUsDao.findAlls();
	}

	public String deletePost(Long id) {
		// TODO Auto-generated method stub
		contactUsDao.deleteById(id);

		return null;
	}

	public void sendReplay(String email, String subject, String replayMsg)
			throws MessagingException, UnsupportedEncodingException {
		String toAddress = email;
		String fromAddress = "skty250@gmail.com";
		String senderName = "Hibret Bank";
		String adminsubject = "I hope this email finds you well.";
		String content = "Dear [[uname]],<br>" + "<br> Here is your replay for your inquiriy!" + "<br>[[msgContent]]"
				+ "<br><br>" + "Thank you,<br>" + "Elearn Team";

		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);

		helper.setFrom(fromAddress, senderName);
		helper.setTo(toAddress);
		helper.setSubject(adminsubject);

		content = content.replace("[[uname]]", email);
		content = content.replace("[[msgContent]]", replayMsg);

		helper.setText(content, true);

		mailSender.send(message);

	}

	public ContactUs findById(Long id) {
		ContactUs status = contactUsDao.findById(id).orElse(null);
		return status;
	}

}
