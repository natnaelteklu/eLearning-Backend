package com.elearning.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.elearning.dao.SessionsDao;
import com.elearning.dao.UserLogDao;
import com.elearning.entity.Sessions;
import com.elearning.entity.UserLog;
import com.elearning.model.UserLogModel;

@Service
public class SessionAndUserLogService {

	@Autowired
	private SessionsDao sessionDao;
	
	@Autowired
	private UserLogDao logDao;
	
	
	public void addSession(Sessions session) {
		sessionDao.save(session);
	}
	
	public void addUserLog(UserLog userLog) {
		logDao.save(userLog);
	}
	
	public Sessions getSessionByUserName(String userName) {
		return sessionDao.findByuserName(userName);
	}

	public List<Sessions> getSessionData() {
		return sessionDao.getAllSessionData();
	}

	public List<Sessions> getActiveSessionData() {
		return sessionDao.getActiveSession();
	}

	public List<UserLogModel> getActivityLog() {
		List<UserLog> logs = logDao.getAllActivity();
		List<UserLogModel> models = new ArrayList<>();
		for(UserLog log:logs) {
			UserLogModel model = new UserLogModel(log);
			models.add(model);
		}
		return models;
	}

	public List<UserLogModel> getActivityByDate(String date) {
		List<UserLog> logs = logDao.getByDate(date);
		List<UserLogModel> models = new ArrayList<>();
		for(UserLog log:logs) {
			UserLogModel model = new UserLogModel(log);
			models.add(model);
		}
		return models;
	}
	public List<Sessions> getSessionByDate(String date) {
	     return sessionDao.getByDate(date);
	}
	public List<UserLogModel> getActivityByDateRange(String date) {
		List<UserLog> logs = logDao.getByRange(date);
		List<UserLogModel> models = new ArrayList<>();
		for(UserLog log:logs) {
			UserLogModel model = new UserLogModel(log);
			models.add(model);
		}
		return models;
	}
	
	public List<Sessions> getSessionByDateRange(String date) {
		return sessionDao.getByRange(date);
	}

	public List<UserLogModel> getBetweenDateRange(String startDate, String endDate) {
		
		List<UserLog> logs = logDao.getBetweenDateRange(startDate, endDate);
		List<UserLogModel> models = new ArrayList<>();
		for(UserLog log:logs) {
			UserLogModel model = new UserLogModel(log);
			models.add(model);
		}
		return models;
	}
	
	public List<Sessions> getSessionBetweenDate(String startDate, String endDate) {
		return sessionDao.getBetweenDateRange(startDate,endDate);
	}
	
	public List<UserLogModel> getByUserNameandDate(String userName, String date) {
		
		List<UserLog> logs = logDao.getByuserNameandDate(userName,date);
		List<UserLogModel> models = new ArrayList<>();
		for(UserLog log:logs) {
			UserLogModel model = new UserLogModel(log);
			models.add(model);
		}
		return models;
	}

	public List<Sessions> getSessionByUserNameandDate(String userName, String date) {
		return sessionDao.getByuserIdandDate(userName,date);
	}
	
	public List<UserLogModel> getByUserNameandDateRange(String userName, String date) {

		List<UserLog> logs = logDao.getByuserNameandDateRange(userName,date);
		List<UserLogModel> models = new ArrayList<>();
		for(UserLog log:logs) {
			UserLogModel model = new UserLogModel(log);
			models.add(model);
		}
		return models;
	}
	
	public List<Sessions> getSessionByUserIdDateRange(String userName, String date) {
		return sessionDao.getByUserIdandDateRange(userName,date);
	}
	
	public List<UserLogModel> getActivityByUserName(String userName) {

			List<UserLog> logs = logDao.getActivityByUserName(userName);
			List<UserLogModel> models = new ArrayList<>();
			for(UserLog log:logs) {
				UserLogModel model = new UserLogModel(log);
				models.add(model);
			}
			return models;
	}

	public List<Sessions> getLoginByUserName(String userName) {
		 return sessionDao.findByuserId(userName);
	}
	
	@Scheduled(cron = "0 15 9 * * *")// Executes at 04:45 (4:45 AM) every day
	public void markExpiredEnrollments() {
		System.out.println("Deleting active sessions");
		sessionDao.deleteActiveSessions();
	}

	public void logoutUser(String userName) throws ParseException {
		Sessions session = getSessionByUserName(userName);
        if(session!=null) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa");
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
        Date lastLogin = sdf.parse(session.getLoggedinDate()+" "+session.getLoggedinTime());
        Date logoutTime = sdf.parse(timeStamp);
        Date sessionExpiration = sdf.parse(session.getSessionExpiresAt());
        
        if(sessionExpiration.getTime()<logoutTime.getTime()) {
        	long diffInMillies = Math.abs(lastLogin.getTime() - sessionExpiration.getTime());
            long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
            long DifftoMinute = (diffInMillies/1000)/60;
            long DifftoHours = ((diffInMillies/1000)/60)/60;
            long diffToSeconds = (diffInMillies/1000);
           
            if(session.getLoggedOutAt()==null) {
            	if(DifftoMinute<=1) {session.setSessionDuration(String.valueOf(diffToSeconds)+" seconds");}
             	if(DifftoMinute>=1) {session.setSessionDuration(String.valueOf(DifftoMinute)+" Minute and "+(diffToSeconds-(DifftoMinute*60))+" seconds");}
             	if(DifftoHours>=1) {session.setSessionDuration(String.valueOf(DifftoHours)+" Hour and "+(DifftoMinute-(DifftoHours*60))+ " Minutes");}
             	if(diff>=1) {session.setSessionDuration(String.valueOf(diff)+" Day");}
             	
            	session.setLoggedOutAt(timeStamp);
           	    addSession(session);
            	}
        }
        else if(sessionExpiration.getTime()>logoutTime.getTime()) {
        long diffInMillies = Math.abs(lastLogin.getTime() - logoutTime.getTime());
        long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
        long DifftoMinute = (diffInMillies/1000)/60;
        long DifftoHours = ((diffInMillies/1000)/60)/60;
        long diffToSeconds = (diffInMillies/1000);
        if(session.getLoggedOutAt()==null) {
        	if(DifftoMinute<=1) {session.setSessionDuration(String.valueOf(diffToSeconds)+" seconds");}
         	if(DifftoMinute>=1) {session.setSessionDuration(String.valueOf(DifftoMinute)+" Minute and "+(diffToSeconds-(DifftoMinute*60))+" seconds");}
         	if(DifftoHours>=1) {session.setSessionDuration(String.valueOf(DifftoHours)+" Hour and "+(DifftoMinute-(DifftoHours*60))+ " Minutes");}
         	if(diff>=1) {session.setSessionDuration(String.valueOf(diff)+" Day");}
         	
        	session.setLoggedOutAt(timeStamp);
       	    addSession(session);
        	}
        }
        }
	}

	

	

	

	
	
}
