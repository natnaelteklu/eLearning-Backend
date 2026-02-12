package com.elearning.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.entity.CourseCategory;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.service.CategoryService;
import com.elearning.service.SessionAndUserLogService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@CrossOrigin()
public class CategoryController {

	 @Autowired
	    private CategoryService catService;
	 
	 @Autowired
	    private SessionAndUserLogService sessionService;

	 
	 @Value("${app.upload-path}")
	private String uploadCourse;
	 
	 //CourseCategory WITH FILE
    @PostMapping("/addCategory")
    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<String>  addCategory(@RequestParam(name = "image") MultipartFile file,
	    		@RequestParam(name = "category") String category,@RequestParam(name="userName") String userName) throws IOException, JsonProcessingException {
	        
    	CourseCategory catData = new ObjectMapper().readValue(category,CourseCategory.class);
    	CourseCategory catCheck = catService.getbyCatTitle(catData.getCatTitle());
    	 UserLog userLog = new UserLog();
	    	if(catCheck == null) {
	    	
	    	String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
	    	userLog.setAction("Added Course Category");
	    	User user = new User();
	    	user.setUserName(userName);
	    	userLog.setUser(user);
	    	userLog.setDateTime(timeStamp);
	    	sessionService.addUserLog(userLog);
	    	
	    	String extension = FilenameUtils.getExtension(file.getOriginalFilename());
	        String filename = catData.getCatTitle() + "." + extension;
	        Path FileNameAndPath = Paths.get(uploadCourse+"/CourseFile",filename);
	        	
	        	
	        	try {
	        	
	        		Files.write(FileNameAndPath, file.getBytes());
	        	}
	        	catch (IOException e){
	        		e.printStackTrace();
	        	}
	        	catData.setThumbnail(filename);
	        	catService.addCategory(catData);
	        	 return new ResponseEntity<>(HttpStatus.OK);
	    	}
	    	else {
	    		 return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	    	}
	    }
    //update WITH FILE
    @PutMapping("/updateCategory/{id}")
    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<String>  updateCategory(@PathVariable("id") int id,@RequestParam(name = "image") MultipartFile file,
	    		@RequestParam(name = "category") String category,@RequestParam(name = "userName") String userName) throws IOException, JsonProcessingException {
	        
    	CourseCategory catData = new ObjectMapper().readValue(category,CourseCategory.class);
    	CourseCategory catCheck = catService.getbyId(id);
	    	
	    	if(catCheck != null) {
	    	
	    		StringBuilder fileNames = new StringBuilder();
	    		String extension = FilenameUtils.getExtension(file.getOriginalFilename());
	        	String filename = catData.getCatTitle() + "." + extension;
	        	Path FileNameAndPath = Paths.get(uploadCourse+"/CourseFile",filename);
	        	
	        	
	        	try {
	        	
	        		Files.write(FileNameAndPath, file.getBytes());
	        	}
	        	catch (IOException e){
	        		e.printStackTrace();
	        	}
	        	UserLog userLog = new UserLog();
		    	String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		    	userLog.setAction("Upadated Course Category "+catCheck.getCatTitle());
		    	User user = new User();
		    	user.setUserName(userName);
		    	userLog.setUser(user);
		    	userLog.setDateTime(timeStamp);
		    	sessionService.addUserLog(userLog);
	        	catCheck.setCatTitle(catData.getCatTitle());
	        	catCheck.setThumbnail(filename); 
	        	catCheck.setCatDesc(catData.getCatDesc());
	        	catCheck.setLastModified(catData.getLastModified());
	        	catService.updateCategory(catCheck);
	        	return new ResponseEntity<>(HttpStatus.OK);
	    	}
	    	else {
	    		 return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	    	}
	    }
    @GetMapping("/getCategory")
    public List<CourseCategory> getSections() {
		return catService.getCategory();
    	
    }
    @GetMapping("/getCategorybyId/{id}")
    public CourseCategory getCatById(@PathVariable("id") int id) {
		return catService.getCatById(id);
    	
    }
    @DeleteMapping("/deleteCategory/{id}/{userName}")
    @PreAuthorize("hasRole('ADMIN')")
    public List<CourseCategory> deleteCategory(@PathVariable("id") int id,@PathVariable("userName") String userName) {
    	String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
    	CourseCategory catCheck = catService.getbyId(id);
    	UserLog userLog = new UserLog();
    	userLog.setAction("Deleted Course Category "+catCheck.getCatTitle());
    	User user = new User();
    	user.setUserName(userName);
    	userLog.setUser(user);
    	userLog.setDateTime(timeStamp);
    	sessionService.addUserLog(userLog);
		return catService.deleteCategory(id);
    	
    }
    
}
