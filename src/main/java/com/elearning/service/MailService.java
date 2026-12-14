package com.elearning.service;

import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.elearning.dao.UserDao;
import com.elearning.entity.Course;
import com.elearning.entity.Enrol;
import com.elearning.entity.Notification;
import com.elearning.entity.User;
import com.elearning.model.SendEmailModel;

@Service
public class MailService {

	@Autowired
	private JavaMailSender mailSender;

	@Autowired
	private UserDao userDao;

	public void sendVerificationEmail(User user) throws MessagingException, UnsupportedEncodingException {
		String toAddress = user.getUserName();
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		String subject = "Please complete your registration";
		String content = "Greetings Dear [[name]],<br>" + "Please click the link below to verify your registration:<br>"
				+ "<br><h3><a href=\"[[URL]]\" target=\"_self\">VERIFY</a></h3>"
				+ "<br><br>If you didn’t ask to verify this address, you can ignore this email.<br>" + "Thank you,<br>"
				+ "Human Capital Center of Excellence Department";

		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);

		helper.setFrom(fromAddress, senderName);
		helper.setTo(toAddress);
		helper.setSubject(subject);

		content = content.replace("[[name]]", user.getUserFirstName());
		String verifyURL = "https://propmgt102.hibretbank.com/Hibirlearning/#/verify?code=" + user.getVerifcationCode();

		content = content.replace("[[URL]]", verifyURL);

		helper.setText(content, true);

		mailSender.send(message);

	}

	public void sendStudentEmail(User user) throws MessagingException, UnsupportedEncodingException {

		String timeStamp = new SimpleDateFormat("MMM dd, yyyy").format(new java.util.Date());
		String toAddress = user.getUserName();
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		String subject = "Welcome to Hibret Bank LMS – Your Training Account Details";
		String content = "Greetings Dear [[name]],<br>"
				+ "We are pleased to inform you that a trainee account has been created for you in <strong>Hibret Bank Learning Management System (e-learning)</strong> and "
				+ "invited you to attend a training on <strong>" + timeStamp + "</strong><br>"
				+ "<br> Here is your username, password and link for the training. "
				+ "<br>It is highly recommended that you change your password right away<br>"
				+ "<br> Username: [[uname]]" + "<br> Password: [[password]]" + "<br>"
				+ "<p style=\"margin-bottom:30px;\">Log into Hibret Bank Learning Management System</p>"
				+ "<span style=\"border-radius:24px;padding-top:12px;padding-bottom:12px;padding-left:24px;padding-right:24px;text-align:center;font-size:16px;font-weight:600;text-decoration-line:none;background-color:#099188;color:#ffffff;border-width:1px;border-style:solid;border-color:#099188;line-height:1.25;\">\n"
				+ "	<a href=\"https://propmgt102.hibretbank.com/Hibirlearning/#/index\" aria-hidden=\"true\" style=\"color:#0a66c2;text-decoration:none\" target=\"_blank\" data-saferedirecturl=\"\">"
				+ " <span style=\"color:#ffffff;text-decoration-line:none\"> Click Here </span> </a> </span>"
				+ "<p style=\"margin-top:30px;\">Thank You!</p>" + "Human Capital Center of Excellence Department";

		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);

		helper.setFrom(fromAddress, senderName);
		helper.setTo(toAddress);
		helper.setSubject(subject);

		content = content.replace("[[name]]", user.getUserFirstName());
		content = content.replace("[[uname]]", user.getUserName());
		content = content.replace("[[password]]", user.getUserPassword());

		helper.setText(content, true);

		mailSender.send(message);

	}

	public void sendEmail(User user) throws MessagingException, UnsupportedEncodingException {

		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		String toAddress = user.getUserName();
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		String subject = "Welcome to Hibret Bank LMS – Your Account Details";
		String content = "Greetings Dear [[name]],<br>"
				+ "We are pleased to inform you that an account has been created for you in <strong>Hibret Bank Learning Management System (e-learning)</strong> on <strong>"
				+ timeStamp + "</strong><br>" + "<br>Below are your login credentials for accessing the platform:<br>"
				+ "<strong>Username:</strong> [[uname]]<br>" + "<strong>Password:</strong> [[password]]<br><br>"
				+ "<br>It is highly recommended that you change your password right away<br>"
				+ "<p style=\"margin-bottom:30px;\">Log into Hibret Bank Learning Management System</p>"
				+ "<span style=\"border-radius:24px;padding-top:12px;padding-bottom:12px;padding-left:24px;padding-right:24px;text-align:center;font-size:16px;font-weight:600;text-decoration-line:none;background-color:#099188;color:#ffffff;border-width:1px;border-style:solid;border-color:#099188;line-height:1.25;\">\n"
				+ "	<a href=\"https://propmgt102.hibretbank.com/Hibirlearning/#/index\" aria-hidden=\"true\" style=\"color:#0a66c2;text-decoration:none\" target=\"_blank\" data-saferedirecturl=\"\">"
				+ " <span style=\"color:#ffffff;text-decoration-line:none\"> Click Here </span> </a> </span>"
				+ "<p style=\"margin-top:30px;\">Thank You!</p>"
				+ "<strong>Human Capital Center of Excellence Department</strong>";
		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);

		helper.setFrom(fromAddress, senderName);
		helper.setTo(toAddress);
		helper.setSubject(subject);

		content = content.replace("[[name]]", user.getUserFirstName());
		content = content.replace("[[uname]]", user.getUserName());
		content = content.replace("[[password]]", user.getUserPassword());

		helper.setText(content, true);

		mailSender.send(message);

	}

	public void sendCode(User email) throws MessagingException, UnsupportedEncodingException {
		String toAddress = email.getUserName();
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		String subject = "I hope this email finds you well.";
		String content = "Greetings Dear [[name]],<br>" + "I have send a code for you in hibert elearning:<br>"
				+ "<br> Here is your  Verfication code!" + "<br> Verfication Code: [[code]]" + "<br><br>"
				+ "If you didn't ask to reset password, you can ignore this email<br>" + "Thank you,<br>"
				+ "Human Capital Center of Excellence Department";

		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);
		helper.setSubject(subject);
		helper.setFrom(fromAddress, senderName);
		helper.setTo(toAddress);
		content = content.replace("[[name]]", email.getUserFirstName());
		content = content.replace("[[code]]", email.getVerifcationCode());
		helper.setText(content, true);
		mailSender.send(message);
	}

	public void sendReExamInvitaionEmail(User email, Enrol enrol)
			throws MessagingException, UnsupportedEncodingException, ParseException {
		String toAddress = email.getUserName();
		String managerAddress = email.getManagerEmail();
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		SimpleDateFormat inputFormatter = new SimpleDateFormat("yyyy-MM-dd");
		Date date = inputFormatter.parse(enrol.getExpirationDate());
		String timeStamp = new SimpleDateFormat("MMM dd, yyyy").format(new java.util.Date());
		SimpleDateFormat outputFormatter = new SimpleDateFormat("MMM dd, yyyy");
		String formattedExpirationDate = outputFormatter.format(date);

		String subject = "Re-Exam Invitaion Notification";
		String content = """
				Greetings Dear [[name]],<br><br>
				We would like to inform you that we give you the opportunity to retake the exam for the course <strong>[[courseTitle]]</strong>.
				     <br>
				     Your training expiration date has extended to <strong>[[expirationDate]]</strong>,
				     which means you can take the exam again before the new expiration date.<br><br>
				     Please make sure to complete the course before the expiration date to receive your certification.<br><br>
				<a href="https://propmgt102.hibretbank.com/Hibirlearning"
				   style="display:inline-block; padding:12px 24px; font-size:16px;
				          color:#fff; background-color:#099188; text-decoration:none;
				          border-radius:5px;">
				    Start Learning Now
				</a><br><br>
				<p style="margin-top:30px;">Best Regards,<br>
				<strong>Human Capital Center of Excellence Department</strong></p>
				""";

		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);

		if (managerAddress != null && !managerAddress.trim().isEmpty()) {
			helper.setCc(managerAddress);
		}

		helper.setFrom(fromAddress, senderName);
		helper.setTo(toAddress);
		helper.setSubject(subject);

		content = content.replace("[[name]]", email.getUserFirstName() + " " + email.getUserMiddleName());
		content = content.replace("[[courseTitle]]", enrol.getCourse().getTitle());
		content = content.replace("[[timeStamp]]", timeStamp);
		content = content.replace("[[expirationDate]]", formattedExpirationDate);
		helper.setText(content, true);
		mailSender.send(message);
	}

	public void sendExtensionEmail(User email, Enrol enrol)
			throws MessagingException, UnsupportedEncodingException, ParseException {
		String toAddress = email.getUserName();
		String managerAddress = email.getManagerEmail();
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		SimpleDateFormat inputFormatter = new SimpleDateFormat("yyyy-MM-dd");
		Date date = inputFormatter.parse(enrol.getExpirationDate());
		String timeStamp = new SimpleDateFormat("MMM dd, yyyy").format(new java.util.Date());
		SimpleDateFormat outputFormatter = new SimpleDateFormat("MMM dd, yyyy");
		String formattedExpirationDate = outputFormatter.format(date);

		String subject = "Training Extension Notification";
		String content = """
				Greetings Dear [[name]],<br><br>
				Congratulations! We are pleased to inform you that your training expiration date for <strong>[[courseTitle]]</strong> has been extended
				to <strong>[[expirationDate]]</strong>.
				This course will remain active until <strong>[[expirationDate]]</strong>,
				so be sure to complete it before then.<br><br>
				<a href="https://propmgt102.hibretbank.com/Hibirlearning"
				   style="display:inline-block; padding:12px 24px; font-size:16px;
				          color:#fff; background-color:#099188; text-decoration:none;
				          border-radius:5px;">
				    Start Learning Now
				</a><br><br>
				<p style="margin-top:30px;">Best Regards,<br>
				<strong>Human Capital Center of Excellence Department</strong></p>
				""";

		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);

		if (managerAddress != null && !managerAddress.trim().isEmpty()) {
			helper.setCc(managerAddress);
		}

		helper.setFrom(fromAddress, senderName);
		helper.setTo(toAddress);
		helper.setSubject(subject);
		content = content.replace("[[name]]", email.getUserFirstName() + " " + email.getUserMiddleName());
		content = content.replace("[[courseTitle]]", enrol.getCourse().getTitle());
		content = content.replace("[[timeStamp]]", timeStamp);
		content = content.replace("[[expirationDate]]", formattedExpirationDate);
		helper.setText(content, true);
		mailSender.send(message);
	}

	public void submitEmail(List<SendEmailModel> emailList) throws MessagingException, UnsupportedEncodingException {
		for (int i = 0; i < emailList.size(); i++) {
			String senderName = "Hibret Bank";
			String fromAddress = "UBSC-LMS@hibretbank.com.et";
			SendEmailModel sendEmailModel = new SendEmailModel();
			sendEmailModel = emailList.get(i);
			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message);

			helper.setFrom(fromAddress, senderName);
			helper.setTo(sendEmailModel.getToAddress());
			helper.setSubject(sendEmailModel.getSubject());

			helper.setCc(sendEmailModel.getCc());

			helper.setText(sendEmailModel.getContent(), true);
			// helper.addAttachment(sendEmailModel.getFile().getOriginalFilename(),
			// sendEmailModel.getFile());
			mailSender.send(message);

		}

	}
	
	public void sendTrainingInvitationEmail(List<Enrol> model, Course course, String expirationDate)
			throws MessagingException, UnsupportedEncodingException, ParseException {
		String timeStamp = new SimpleDateFormat("MMM d, yyyy").format(new java.util.Date());
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		String subject = "Training Invitation – Hibir Learning Management System";
		SimpleDateFormat inputFormatter = new SimpleDateFormat("yyyy-MM-dd");
		Date date = inputFormatter.parse(expirationDate);

		SimpleDateFormat outputFormatter = new SimpleDateFormat("MMM d, yyyy");
		String formattedExpirationDate = outputFormatter.format(date);
		for (Enrol enrol : model) {
			String toAddress = enrol.getUser().getUserName();
			User user = userDao.findByuserNameIgnoreCase(toAddress);
			String managerAddress = user.getManagerEmail();
			String name = user.getUserFirstName() + " " + user.getUserMiddleName();
			String content = "Greetings Dear [[name]],<br><br>"
					+ "Congratulations! You are invited to attend a training on <strong>[[courseTitle]]</strong> "
					+ "on the <strong>Hibir Learning Management System (e-learning)</strong>. "
					+ "We are pleased to inform you that your training session is scheduled from "
					+ "<strong>[[timeStamp]] to [[expirationDate]]</strong>. "
					+ "This course will remain active until <strong>[[expirationDate]]</strong>, "
					+ "so be sure to complete it before then.<br><br>"
					+ "<a href=\"https://propmgt102.hibretbank.com/Hibirlearning/#/index\" "
					+ "style=\"display:inline-block; padding:12px 24px; font-size:16px; color:#fff; background-color:#099188; text-decoration:none; border-radius:5px;\">"
					+ "Start Learning Now</a><br><br>" + "<p style=\"margin-top:30px;\">Best Regards,<br>"
					+ "<strong>Human Capital Center of Excellence Department</strong></p>";

			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message);

			helper.setFrom(fromAddress, senderName);
			helper.setTo(toAddress);
			helper.setSubject(subject);

			if (managerAddress != null && !managerAddress.trim().isEmpty()) {
				helper.setCc(managerAddress);
			}

			content = content.replace("[[name]]", name);
			content = content.replace("[[courseTitle]]", course.getTitle());
			content = content.replace("[[timeStamp]]", timeStamp);
			content = content.replace("[[expirationDate]]", formattedExpirationDate);

			helper.setText(content, true);

			mailSender.send(message);
		}

	}

	public void sendTrainingExpiredEmail(List<Enrol> model, String expirationDate)
			throws MessagingException, UnsupportedEncodingException, ParseException {
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		String subject = "Important: Your Training Session Has Expired";
		SimpleDateFormat inputFormatter = new SimpleDateFormat("yyyy-MM-dd");
		Date date = inputFormatter.parse(expirationDate);

		SimpleDateFormat outputFormatter = new SimpleDateFormat("MMM dd, yyyy");
		String formattedExpirationDate = outputFormatter.format(date);

		for (Enrol enrol : model) {
			String toAddress = enrol.getUser().getUserName();
			String managerAddress = enrol.getUser().getManagerEmail();
			String name = enrol.getUser().getUserFirstName() + " " + enrol.getUser().getUserMiddleName();
			String content = "Greetings Dear [[name]],<br><br>" + "We hope this email finds you well.<br><br>"
					+ "We would like to inform you that your training session on <strong>[[courseTitle]]</strong> "
					+ "in the <strong>Hibir Learning Management System (e-learning)</strong> has expired as of <strong>[[expirationDate]]</strong>.<br><br>"
					+ "As you were unable to complete the training within the allocated time, please contact system administrator for further assistance.<br><br>"
					+ "<p style=\"margin-top:30px;\">Best Regards,<br>"
					+ "<strong>Human Capital Center of Excellence Department</strong></p>";

			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message);

			helper.setFrom(fromAddress, senderName);
			helper.setTo(toAddress);
			helper.setSubject(subject);

			if (managerAddress != null && !managerAddress.trim().isEmpty()) {
				helper.setCc(managerAddress);
			}

			content = content.replace("[[name]]", name);
			content = content.replace("[[courseTitle]]", enrol.getCourse().getTitle());
			content = content.replace("[[expirationDate]]", formattedExpirationDate);

			helper.setText(content, true);

			mailSender.send(message);
		}

	}

	public void sendRegistrationSummaryEmail(String userId, List<Notification> notifications)
			throws MessagingException, UnsupportedEncodingException {
		String toAddress = userId;
		String fromAddress = "UBSC-LMS@hibretbank.com.et";
		String senderName = "Hibret Bank";
		String subject = "Registration Summary Status";
		User user = userDao.findByuserNameIgnoreCase(userId);
		String content;
		String name = (user != null) ? (user.getUserFirstName() + " " + user.getUserMiddleName()) : "User";
		if (notifications == null || notifications.isEmpty()) {
			// ✅ No errors — success
			content = """
					<p>Greetings Dear [[name]],</p>
					<p>All users were successfully registered without any issues.</p>
					<p>Thank you,<br>Human Capital Center of Excellence Department</p>
					""";
		} else {
			List<String> sortedMessages = notifications.stream()
				    .map(Notification::getContent)
				    .sorted(Comparator.comparingInt(this::extractRowNumber))
				    .toList();
			StringBuilder errorList = new StringBuilder("<ul>");
			for (String message : sortedMessages) {
			    errorList.append("<li>").append(message).append("</li>");
			}
			errorList.append("</ul>");

			content = """
					<p>Greetings Dear [[name]],</p>
					<p>The registration process has been completed for all users, but the following issues were encountered:</p>
					"""
					+ errorList + """
							<p>Please review and take appropriate action.</p>
							<p>Thank you,<br>Human Capital Center of Excellence Department</p>
							""";
		}

		// Compose and send email
		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message, true);
		content = content.replace("[[name]]", name);
		helper.setFrom(fromAddress, senderName);
		helper.setTo(toAddress);
		helper.setSubject(subject);
		helper.setText(content, true); // true = HTML

		mailSender.send(message);
	}
	
	private int extractRowNumber(String message) {
	    try {
	        Pattern pattern = Pattern.compile("at row (\\d+)");
	        Matcher matcher = pattern.matcher(message);
	        if (matcher.find()) {
	            return Integer.parseInt(matcher.group(1));
	        }
	    } catch (Exception e) { 
	    }
	    return Integer.MAX_VALUE; 
	}

	
	public void sendEnrollmentSummaryEmail(String userId, List<Notification> notifications)
	        throws MessagingException, UnsupportedEncodingException {
	    String toAddress = userId;
	    String fromAddress = "UBSC-LMS@hibretbank.com.et";
	    String senderName = "Hibret Bank";
	    String subject = "Course Enrollment Summary Status";

	    User user = userDao.findByuserNameIgnoreCase(userId);
	    String name = (user != null) ? user.getUserFirstName() + " " + user.getUserMiddleName() : "User";

	    String content;
	    if (notifications == null || notifications.isEmpty()) {
	        content = """
	            <p>Greetings Dear [[name]],</p>
	            <p>All users have been successfully enrolled into the course.</p>
	            <p>Best Regards,<br>Human Capital Center of Excellence Department</p>
	        """;
	    } else {
	        List<String> sortedMessages = notifications.stream()
	            .map(Notification::getContent)
	            .sorted(Comparator.comparingInt(this::extractRowNumber))
	            .toList();

	        StringBuilder errorList = new StringBuilder("<ul>");
	        for (String message : sortedMessages) {
	            errorList.append("<li>").append(message).append("</li>");
	        }
	        errorList.append("</ul>");

	        content = """
	            <p>Greetings Dear [[name]],</p>
	            <p>The enrollment process has been completed, but the following issues were encountered:</p>
	            """ + errorList + """
	            <p>Please review and take appropriate action.</p>
	            <p>Best Regards,<br>Human Capital Center of Excellence Department</p>
	        """;
	    }

	    // Send email
	    MimeMessage message = mailSender.createMimeMessage();
	    MimeMessageHelper helper = new MimeMessageHelper(message, true);
	    helper.setFrom(fromAddress, senderName);
	    helper.setTo(toAddress);
	    helper.setSubject(subject);
	    helper.setText(content.replace("[[name]]", name), true);

	    mailSender.send(message);
	}
	
}
