package com.elearning.service;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.elearning.dao.RoleDao;
import com.elearning.dao.UserDao;
import com.elearning.entity.Role;
import com.elearning.entity.User;

@Service
public class TrainerService {

	 @Autowired
	    private UserDao userDao;

	    @Autowired
	    private RoleDao roleDao;

	    @Autowired
	    private PasswordEncoder passwordEncoder;
	    
	    public User registerNewTrainer(User user) {
	        Role role = roleDao.findById("TRAINER").get();
	        Set<Role> userRoles = new HashSet<>();
	        userRoles.add(role);
	        user.setRole(userRoles);
	        user.setUserStatus(1);
	        user.setUserPassword(getEncodedPassword(user.getUserPassword()));

	        return userDao.save(user);
	    }
	    
	    public User getByusername(String username) {
	    	return userDao.findByuserNameIgnoreCase(username);
	    }
	    
		public List<User> getTrainers(String userRole) {
			
			return userDao.findTrainerByuserRole(userRole);
		}
	    
	    public String getEncodedPassword(String password) {
	        return passwordEncoder.encode(password);
	    }
	    public User getUserByPhoneAndUsername(String userName, String userPhone) {
		
			return userDao.getUserByPhoneAndUserName(userName,userPhone);
		}

		public void deleteTrainer(String userName) {
			userDao.deleteByUserName(userName);
		}
}
