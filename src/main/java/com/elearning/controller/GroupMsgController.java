package com.elearning.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.dao.MessageGroupDao;
import com.elearning.entity.MessageGroup;
import com.elearning.entity.Notification;
import com.elearning.model.MessageGroupModel;
import com.elearning.model.UserChatgroupModel;
import com.elearning.service.GroupMessageService;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import com.elearning.util.TokenGenerator;

@RestController
@CrossOrigin()
public class GroupMsgController {
	@Value("${app.upload-path:E:/apache-tomcat-8.5.88/webapps/Hibirlearning/assets}")
	private String uploadPath;

	@Autowired
	private MessageGroupDao msgGroupDao;

	@Autowired
	private GroupMessageService groupMsgService;

	@PostMapping({ "/createmsggroup" })
	public ResponseEntity<String> createmsggroup(@RequestParam(name = "messageImage") MultipartFile file,
			@RequestParam(name = "msgGroup") String msgGroup) throws IOException, JacksonException {

		MessageGroupModel mesgGroup = new ObjectMapper().readValue(msgGroup, MessageGroupModel.class);

		String extension = FilenameUtils.getExtension(file.getOriginalFilename());
		String filename = mesgGroup.getGroupName() + TokenGenerator.make(5) + "." + extension;
		MessageGroup checkFile = msgGroupDao.getBygroupImage(filename);
		while (checkFile != null) {
			filename = mesgGroup.getGroupName() + TokenGenerator.make(5) + "." + extension;
			checkFile = msgGroupDao.getBygroupImage(filename);
		}
		Path FileNameAndPath = Paths.get(uploadPath, "groupChatImages", filename);

		try {

			Files.write(FileNameAndPath, file.getBytes());
		} catch (IOException e) {
			e.printStackTrace();
		}
		mesgGroup.setGroupImage(filename);
		groupMsgService.createGroup(mesgGroup);
		return new ResponseEntity<>(HttpStatus.OK);

	}

	@DeleteMapping("/deletemsggroup/{id}")
	public ResponseEntity<String> deleteGroup(@PathVariable Long id) {
		groupMsgService.deleteGroup(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/getUserGroup/{userId}")
	public List<MessageGroupModel> getBycreatedBy(@PathVariable("userId") String userId) {
		return groupMsgService.getBycreatedBy(userId);
	}

	@GetMapping("/getUserAddedGroup/{userId}")
	public List<UserChatgroupModel> getUserAddedGroup(@PathVariable("userId") String userId) {
		return groupMsgService.getUserAddedGroup(userId);
	}

	@DeleteMapping("/leaveGroup/{userId}/{groupId}")
	public ResponseEntity<String> leaveGroup(@PathVariable("userId") String userId,
			@PathVariable("groupId") Long groupId) {
		return groupMsgService.leaveGroup(userId, groupId);
	}

	@GetMapping("/getGroupDataById/{id}")
	public MessageGroupModel getGroupDataById(@PathVariable("id") Long id) {
		return groupMsgService.getGroupDataById(id);
	}

	@PostMapping("/addUserToGroup/{id}")
	public ResponseEntity<String> addUserToGroup(@PathVariable("id") Long id, @RequestParam("userName") String userName,
			@RequestParam("dateAdded") String dateAded) {
		UserChatgroupModel usrChatGroup = new UserChatgroupModel();
		usrChatGroup.setGroupId(id);
		usrChatGroup.setAddedAt(dateAded);
		usrChatGroup.setUserId(userName);
		return groupMsgService.addUserToGroup(usrChatGroup);
	}

}
