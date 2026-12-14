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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.dao.MessageDao.ContactUserName;
import com.elearning.dao.MessageDao.GroupUser;
import com.elearning.dao.MessageDao.LastMessage;
import com.elearning.dao.MessageDao.UnreadMessage;
import com.elearning.entity.Message;
import com.elearning.service.MessageService;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import com.elearning.util.TokenGenerator;


@RestController
@CrossOrigin()
public class MessageController {
	@Autowired
	private MessageService messageService;
	
	@Value("${app.upload-path:E:/apache-tomcat-8.5.88/webapps/Hibirlearning/assets}")
	private String uploadPath;
	
    @PostMapping("/sendMessage")
    public Message sendMessage(@RequestBody Message message) {
    	return messageService.sendMessage(message);

		}
    @GetMapping({"/getMessage/{userName}/{receiver}"})
    public List<Message> getMessage(@PathVariable("userName") String username, @PathVariable("receiver")String receiver){

        return messageService.getMessage(username,receiver);
    }
    
    @GetMapping({"/getLastMessage/{userName}/{receiver}"})
    public LastMessage getLastMessage(@PathVariable("userName") String username,@PathVariable("receiver") String receiver) {
    	return messageService.getLastMessage(username,receiver);
	}
    
    @GetMapping({"/getGroupMessage/{groupId}"})
    public List<Message> getGroupMessage(@PathVariable("groupId") String groupId) {
		return messageService.getGroupMessage(groupId);
	}
    
    @GetMapping({"/getUserGroupSenderUsername/{groupId}"})
    public List<GroupUser> getUserGroupSenderUsername(@PathVariable("groupId") String groupId) {
		return messageService.getUserGroupSenderUsername(groupId);
	}
    
    @GetMapping({"/getUserContactUsername/{userName}"})
    public List<ContactUserName> getUserContactUsername(@PathVariable("userName") String username){
        return messageService.getUserContactUsername(username);
    }
    
    
    @GetMapping({"/getCountUnread/{userName}/{receiver}"})
    public UnreadMessage getCountUnread(@PathVariable("userName") String username,@PathVariable("receiver") String receiver) {
    	return messageService.getCountUnread(username,receiver);
	}

    @PutMapping("/setMessageStatus/{userName}/{receiveruserName}")
    public void updateStatus(@PathVariable("userName") String receiver,@PathVariable("receiveruserName") String sender, @RequestBody int msgStatus) {

		List<Message> checkReceiver = messageService.getMessage(receiver,sender);
		
		for(int i=0; i<checkReceiver.size(); i++) {

			checkReceiver.get(i).setMessageStatus(msgStatus);
			 messageService.saveChange(checkReceiver.get(i));
		}
	
		
    }
    @GetMapping({"/getCountAllMessages/{userName}"})
    public Long getCountAllMessages(@PathVariable("userName") String username){
        return messageService.getCountAllMessages(username);
    }
    
    @PostMapping({"/sendFileMessage"})
    public ResponseEntity<String>  sendFileMessage(@RequestParam(name = "image") MultipartFile file,
    		@RequestParam(name = "formValue") String formValue) throws IOException, JacksonException {
	         Message messageData = new ObjectMapper().readValue(formValue,Message.class);
	      
    		String extension = FilenameUtils.getExtension(file.getOriginalFilename());
    		String filename =TokenGenerator.make(7)+ "." + extension;
        	Message checkFile = messageService.getBycontent(filename);
        	while(checkFile!=null) {
        		 filename = TokenGenerator.make(7)+ "." + extension;
            	 checkFile = messageService.getBycontent(filename);
        	}
        	Path FileNameAndPath = Paths.get(uploadPath, "messageFile", filename);
  
        	try {
        	
        		Files.write(FileNameAndPath, file.getBytes());
        	}
        	catch (IOException e){
        		e.printStackTrace();
        	}
        	messageData.setMessageContent(filename);
        	messageService.sendFileMessage(messageData);
        	return new ResponseEntity<>(HttpStatus.OK);
    	
    	
    }
   @DeleteMapping("/deleteMessageById/{id}")
	public ResponseEntity<String> deleteMessageById(@PathVariable Long id) {
    	messageService.deleteMessageById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
}
