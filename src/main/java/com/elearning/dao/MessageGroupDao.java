package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.entity.MessageGroup;

public interface MessageGroupDao extends JpaRepository<MessageGroup,Long>{

	MessageGroup getBygroupImage(String filename);
	
	List<MessageGroup> getByuser_UserName(String userId);

	MessageGroup findByid(Long id);

}
