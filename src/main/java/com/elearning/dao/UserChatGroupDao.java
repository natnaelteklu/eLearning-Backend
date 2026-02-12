package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.elearning.entity.UserChatgroup;

public interface UserChatGroupDao extends JpaRepository<UserChatgroup,Long>{

	@Query(value = "SELECT * FROM user_chatgroup WHERE user_id=?1 and group_id=?2", nativeQuery=true)
	UserChatgroup findByuserIdAndgroupId(String userId, long groupId);

	List<UserChatgroup> findByuser_UserName(String userId);

	@Transactional
	void deleteByuser_UserNameAndMessageGroup_Id(String userId,Long groupId);

}
