package com.elearning.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.elearning.dao.UserDao;
import com.elearning.entity.Role;
import com.elearning.entity.User;

// Retained for compatibility; primary UserDetailsService bean is JwtUserDetailsService
public class UserDetailsServiceImpl implements UserDetailsService {

	 @Autowired
	  private UserDao userDao;

	 @Override
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	        User user = userDao.findByuserNameIgnoreCase(username);
	        if (user == null) {
	            throw new UsernameNotFoundException("User not found with username: " + username);
	        }
	        return new org.springframework.security.core.userdetails.User(
	                user.getUserName(), user.getUserPassword(),
	                getAuthorities(user.getRole()));
	    }

	    private Collection<? extends GrantedAuthority> getAuthorities(Set<Role> set) {
	        List<GrantedAuthority> authorities = new ArrayList<>();
	        for (Role role : set) {
	            authorities.add(new SimpleGrantedAuthority(role.getRoleName().toUpperCase()));
	        }
	        return authorities;
	    }
}  


