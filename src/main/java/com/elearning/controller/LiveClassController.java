package com.elearning.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

import com.elearning.entity.Attendance;
import com.elearning.entity.Course;
import com.elearning.entity.Enrol;
import com.elearning.entity.LiveClass;
import com.elearning.entity.Notification;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.AttendanceModel;
import com.elearning.model.EnrolModel;
import com.elearning.model.LiveClassModel;
import com.elearning.service.CourseService;
import com.elearning.service.EnrolService;
import com.elearning.service.LiveClassService;
import com.elearning.service.NotificationService;
import com.elearning.service.SessionAndUserLogService;

@RestController
@CrossOrigin()
public class LiveClassController {

	@Autowired
	private LiveClassService liveService;
	
	 @Autowired
	 private SessionAndUserLogService sessionService;
	 
	 @Autowired
	 private EnrolService enrollService;
	 
	 @Autowired
	 private NotificationService notiService;
	 
	 @Autowired
	 private CourseService courseService;

	 
	 @PostMapping("/addLiveClass/{userId}")
	 @PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	    public  LiveClass addLiveClass(@RequestBody LiveClassModel liveClass,@PathVariable("userId") String userName) {
		 LiveClass live = new LiveClass(liveClass);
		 
		 Course courseData = courseService.getCoursesById(liveClass.getCourseId());
		 List<Enrol> enrolData = enrollService.getEnrollByCourseId(liveClass.getCourseId());
		 List<Notification> notifications = new ArrayList<>();
	     List<EnrolModel> models = new ArrayList<>();
	     for(Enrol data:enrolData) {
	    	 EnrolModel model = new EnrolModel(data);
	    	 models.add(model);
	     }
		 for(EnrolModel data:models) {
			 if(data.getProgress() != 100.00) {
			 Notification notification = new Notification();
			 notification.setContent("Dear "+data.getUserId()+ "<br> This is to announce you that a live class "
			 		+ "is just added to course <b>"+courseData.getTitle()+"</b>. It will start on <b>"+liveClass.getLiveClassDate()+
			 		" "+liveClass.getLiveClassTime()+ "</b>"+" You are Invited to join link <br>"+ "<a href='"+
			 		"https://zoom.us/wc/join/"+liveClass.getMeetingId()+"?pwd="+liveClass.getMettingPassword()+"' target='_blank'"
			 				+ " style='text-decoration:none;text-size:18;'>"+
			 		"Join Now</a><br><br>Sincerly,<br>Human Capital Center of Excellence Department");
			 notification.setDateAdded(liveClass.getDateAdded());
			 notification.setNotiStatus(0);
			 notification.setNotiType("info");
			 notification.setUserId(data.getUserId());
			 notifications.add(notification);
			 }
			}
		 if(notifications != null) {
		 notiService.submitNotification(notifications);
		 }
		 
		 String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
		 UserLog userLog = new UserLog();
		 userLog.setAction("Added New Live Class that starts on "+liveClass.getLiveClassDate());
	    	User user = new User();
	    	user.setUserName(userName);
	    	userLog.setUser(user);
	     userLog.setDateTime(timeStamp);
	     sessionService.addUserLog(userLog);
	     
	     return liveService.addLiveClass(live);
	    }
	    
	 
	    @GetMapping("/getLiveClassByCourseId/{id}")
	    public List<LiveClassModel> getLiveClassByCourseId(@PathVariable("id") long id) {
			return liveService.getLiveClassByCourseId(id);
	    	
	    }
	    
	   @GetMapping("/getLiveClassById/{id}")
	   public LiveClassModel getLiveClassById(@PathVariable("id") Long id) {
			return liveService.getLiveClassById(id);
	    	
	    }
	   @PutMapping("/updateLiveClassById/{id}")
	   @PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	   public ResponseEntity<String> updateLiveClassById(@RequestBody LiveClassModel liveClass, @PathVariable long id){
		   return liveService.updateLiveClassById(liveClass,id);
	   }
	   
	   @DeleteMapping("/deleteLiveClassById/{id}/{userName}")
	   @PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	   public ResponseEntity<String> deleteLiveClassById(@PathVariable(name="id") Long id,@PathVariable(name="userName") String userName ) {
			return liveService.deleteLiveClassById(id,userName);
	    	
	    }
	   
	   @PostMapping({"/submitAttendance"})
	   @PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
	   public ResponseEntity<String> submitAttendance (@RequestBody List<AttendanceModel> attendance){
		   LiveClass liveClassData = liveService.getByClassId(attendance.get(0).getClassId()); 
		   if(liveClassData!=null) {
			   List<Attendance> attend = new ArrayList<>();
			   
			   for(int i=0; i<attendance.size(); i++) {
				   attendance.get(i).setClassDate(liveClassData.getLiveClassDate());
				   attendance.get(i).setClassTime(liveClassData.getLiveClassTime());
				   Attendance newAtt = new Attendance(attendance.get(i));
				   attend.add(newAtt);
			   }
			   
			   liveService.submitAttendance(attend);
		       return new ResponseEntity<>(HttpStatus.OK);
		   }
		   return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

	   }
	    @GetMapping("/getAttendanceByClassId/{classId}")
	    public List<AttendanceModel> getAttendanceByClassId(@PathVariable("classId") Long id) {
			return liveService.getAttendanceByClassId(id);
	    	
	    }
	    
		@GetMapping("/attendanceList")
		public List<AttendanceModel> getAttendance() {
			return liveService.getAttendance();

		}
		@GetMapping("/attendanceListByUserName/{userName}")
		public List<AttendanceModel> attendanceListByUserName(@PathVariable("userName") String userName) {
			return liveService.attendanceListByUserName(userName);
		}
		@GetMapping("/getAllLiveClass")
		public List<LiveClassModel> getAllLiveClass() {
			return liveService.getAllLiveClass();
		}
		@DeleteMapping("/deleteAttendanceById/{id}")
		   @PreAuthorize("hasRole('ADMIN') OR hasRole('TRAINER')")
		   public ResponseEntity<String> deleteAttendanceById(@PathVariable(name="id") Long id ) {
				return liveService.deleteAttendanceById(id);
		    	
		    }
}
