package com.elearning.controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elearning.entity.Sessions;
import com.elearning.model.UserLogModel;
import com.elearning.service.SessionAndUserLogService;

@RestController
@CrossOrigin()
public class SessionController {

	@Autowired
	private SessionAndUserLogService sessionService;
	
    @PutMapping({"/logoutUser/{userName}"})
    public Boolean logoutUser(@PathVariable("userName") String userName) throws ParseException{
        sessionService.logoutUser(userName);
        return true;
    }
    
    @GetMapping({"/getSessionData"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<Sessions> getSessionData(){
        return sessionService.getSessionData();
    }
    
    @GetMapping({"/getActiveSessionData"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<Sessions> getActiveSessionData(){
        return sessionService.getActiveSessionData();
    }
    
    @GetMapping({"/getActivityLog"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserLogModel> getActivityLog(){
        return sessionService.getActivityLog();
    }
    
    @GetMapping({"/getActivityByDate/{date}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserLogModel> getActivityByDate(@PathVariable(name="date") String date){
        return sessionService.getActivityByDate(date);
    }
    
    @GetMapping({"/getSessionByDate/{date}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<Sessions> getSessionByDate(@PathVariable(name="date") String date){
        return sessionService.getSessionByDate(date);
    }
    
    @GetMapping({"/getSessionByUserName/{userName}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<Sessions> getSessionByUserName(@PathVariable(name="userName") String userName){
        return sessionService.getLoginByUserName(userName);
    }
    
    @GetMapping({"/getActivityByUserName/{userName}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserLogModel> getActivityByUserName(@PathVariable(name="userName") String userName){
        return sessionService.getActivityByUserName(userName);
    }
    
    @GetMapping({"/getActivityByDateRange/{date}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserLogModel> getActivityByDateRange(@PathVariable(name="date") String date){
        return sessionService.getActivityByDateRange(date);
    }
    
    @GetMapping({"/getSessionByDateRange/{date}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<Sessions> getSessionByDateRange(@PathVariable(name="date") String date){
        return sessionService.getSessionByDateRange(date);
    }
    
    @GetMapping({"/getBetweenDateRange/{startDate}/{endDate}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserLogModel> getBetweenDateRange(@PathVariable(name="startDate") String startDate,@PathVariable(name="endDate") String endDate){
        return sessionService.getBetweenDateRange(startDate,endDate);
    }
    
    @GetMapping({"/getSessionBetweenDate/{startDate}/{endDate}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<Sessions> getSessionBetweenDate(@PathVariable(name="startDate") String startDate,@PathVariable(name="endDate") String endDate){
        return sessionService.getSessionBetweenDate(startDate,endDate);
    }
    
    @GetMapping({"/getByUserNameandDate/{userName}/{date}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserLogModel> getByUserNameandDate(@PathVariable(name="userName") String userName,@PathVariable(name="date") String date){
        return sessionService.getByUserNameandDate(userName,date);
    }
    
    @GetMapping({"/getSessionByUserNameandDate/{userName}/{date}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<Sessions> getSessionByUserNameandDate(@PathVariable(name="userName") String userName,@PathVariable(name="date") String date){
        return sessionService.getSessionByUserNameandDate(userName,date);
    }
    
    @GetMapping({"/getByUserNameandDateRange/{userName}/{date}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserLogModel> getByUserNameandDateRange(@PathVariable(name="userName") String userName,@PathVariable(name="date") String date){
        return sessionService.getByUserNameandDateRange(userName,date);
    }
    
    @GetMapping({"/getSessionByUserNameandDateRange/{userName}/{date}"})
    @PreAuthorize("hasRole('ADMIN')")
    public List<Sessions> getSessionByUserNameandDateRange(@PathVariable(name="userName") String userName,@PathVariable(name="date") String date){
        return sessionService.getSessionByUserIdDateRange(userName,date);
    }
}
