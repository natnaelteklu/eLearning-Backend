package com.elearning.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.elearning.dao.UserDao;
import com.elearning.entity.JwtRequest;
import com.elearning.entity.JwtResponse;
import com.elearning.entity.Sessions;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.jwt.util.JwtUtil;

@Service
public class JwtService implements UserDetailsService {

    

	@Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDao userDao;

    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private SessionAndUserLogService sessionService;
    Date expirationTime = null;
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa");
    public JwtResponse createJwtToken(JwtRequest jwtRequest) throws Exception {
        String userName = jwtRequest.getUserName().toLowerCase().replace("@hibretbank.com.et", "");
        userName = userName.concat("@hibretbank.com.et");
        String userPassword = jwtRequest.getUserPassword();
       
        authenticate(userName, userPassword);
        UserDetails userDetails = loadUserByUsername(userName);
        String newGeneratedToken = jwtUtil.generateToken(userDetails);
        String date = new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        String time = new SimpleDateFormat("HH:mm:ss aa").format(new java.util.Date());
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
        expirationTime = jwtUtil.getExpirationDateFromToken(newGeneratedToken);
        Sessions session = new Sessions();
        Sessions exsitingSession = sessionService.getSessionByUserName(userName);
        if(exsitingSession!=null) {
        	if(exsitingSession!=null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa");
                String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());
                Date lastLogin = sdf.parse(exsitingSession.getLoggedinDate()+" "+exsitingSession.getLoggedinTime());
                Date logoutTime = sdf.parse(currentTime);
                Date sessionExpiration = sdf.parse(exsitingSession.getSessionExpiresAt());
                
                if(sessionExpiration.getTime()<logoutTime.getTime()) {
                	long diffInMillies = Math.abs(lastLogin.getTime() - sessionExpiration.getTime());
                    long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
                    long DifftoMinute = (diffInMillies/1000)/60;
                    long DifftoHours = ((diffInMillies/1000)/60)/60;
                    long diffToSeconds = (diffInMillies/1000);
                   
                    if(exsitingSession.getLoggedOutAt()==null) {
                    	if(DifftoMinute<=1) {exsitingSession.setSessionDuration(String.valueOf(diffToSeconds)+" seconds");}
                     	if(DifftoMinute>=1) {exsitingSession.setSessionDuration(String.valueOf(DifftoMinute)+" Minute and "+(diffToSeconds-(DifftoMinute*60))+" seconds");}
                     	if(DifftoHours>=1) {exsitingSession.setSessionDuration(String.valueOf(DifftoHours)+" Hour and "+(DifftoMinute-(DifftoHours*60))+ " Minutes");}
                     	if(diff>=1) {exsitingSession.setSessionDuration(String.valueOf(diff)+" Day");}
                     	
                     	exsitingSession.setLoggedOutAt(timeStamp);
                   	    sessionService.addSession(exsitingSession);
                    	}
                }
                else if(sessionExpiration.getTime()>logoutTime.getTime()) {
                	System.out.println("Jwt Not expried");
                long diffInMillies = Math.abs(lastLogin.getTime() - logoutTime.getTime());
                long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
                long DifftoMinute = (diffInMillies/1000)/60;
                long DifftoHours = ((diffInMillies/1000)/60)/60;
                long diffToSeconds = (diffInMillies/1000);
                if(exsitingSession.getLoggedOutAt()==null) {
                	if(DifftoMinute<=1) {exsitingSession.setSessionDuration(String.valueOf(diffToSeconds)+" seconds");}
                 	if(DifftoMinute>=1) {exsitingSession.setSessionDuration(String.valueOf(DifftoMinute)+" Minute and "+(diffToSeconds-(DifftoMinute*60))+" seconds");}
                 	if(DifftoHours>=1) {exsitingSession.setSessionDuration(String.valueOf(DifftoHours)+" Hour and "+(DifftoMinute-(DifftoHours*60))+ " Minutes");}
                 	if(diff>=1) {exsitingSession.setSessionDuration(String.valueOf(diff)+" Day");}
                 	
                 	exsitingSession.setLoggedOutAt(timeStamp);
               	    sessionService.addSession(exsitingSession);
                	}
                }
        }
       }
        session.setLoggedinDate(date);
        session.setLoggedinTime(time);
        session.setUserId(userDetails.getUsername());
        session.setSessionExpiresAt(sdf.format(expirationTime));
        sessionService.addSession(session);
        UserLog userLog = new UserLog();
        userLog.setDateTime(timeStamp);
        userLog.setAction("Loggedin to System");
        User user1 = new User();
        user1.setUserName(userDetails.getUsername());
        userLog.setUser(user1);
        sessionService.addUserLog(userLog);
        User user = userDao.findById(userName).get();
        return new JwtResponse(user, newGeneratedToken);
 
    }

    public JwtResponse refreshToken(String userName) throws Exception{
        UserDetails userDetails = loadUserByUsername(userName);
        String newGeneratedToken = jwtUtil.generateToken(userDetails);
        User user = userDao.findById(userName).get();
    	return new JwtResponse(user, newGeneratedToken);
    	}
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userDao.findByuserNameIgnoreCase(username);
        Integer status = user.getUserStatus();
        if (status == 1) {
        	
        	return new org.springframework.security.core.userdetails.User(
                    user.getUserName(),
                    user.getUserPassword(),
                    getAuthority(user)
   );
        } else {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
    }
  
    private Set<SimpleGrantedAuthority> getAuthority(User user) {
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        
        user.getRole().forEach(role -> {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleName()
            ));
            System.out.println(role.getRoleName());
        });
        return authorities;
    }

    private void authenticate(String userName, String userPassword) throws Exception {
        try {
        	 
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userName, userPassword));
             
        } catch (DisabledException e) {
            throw new Exception("USER_DISABLED", e);
        } catch (BadCredentialsException e) {
            throw new Exception("INVALID_CREDENTIALS", e);
        }
    }
}
