package com.elearning.dao;

import java.util.List;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.elearning.entity.User;

@Repository
public interface UserDao extends JpaRepository<User, String> {

	User findByuserNameIgnoreCase(String username);

	@Query(value = "select * from users u right outer join user_role r on r.user_id=u.user_name WHERE r.role_id=?1", nativeQuery = true)
	List<User> findByuserRole(String userRole);

	@Query(value = "select * from users u right outer join user_role r on r.user_id=u.user_name WHERE r.role_id=?1", nativeQuery = true)
	List<User> findTrainerByuserRole(String userRole);

	User findByVerifcationCodeIgnoreCase(String code);

	@Query(value = "select count(*) from user_role where role_id=?1", nativeQuery = true)
	Long countByroleId(String userRole);

	@Query(value = "SELECT * FROM users WHERE user_name=?1 or user_phone=?2", nativeQuery = true)
	User getUserByPhoneAndUserName(String userName, String userPhone);

	User findByUserNameIgnoreCaseAndVerifcationCodeIgnoreCase(String code, String userName);

	@Transactional
	void deleteByUserName(String userName);

	@Query(value = "SELECT * FROM users WHERE user_name LIKE %?1% or user_phone LIKE %?1% or user_first_name LIKE %?1%", nativeQuery = true)
	List<User> searchUsers(String userName);

	@Query(value = """
				        SELECT u.*
			FROM users u
			JOIN user_role ur ON u.user_name = ur.user_id
			JOIN role r ON ur.role_id = r.role_name
			WHERE r.role_Name = 'USER'
			AND u.user_name NOT IN (
			    SELECT e.user_id FROM enrol e WHERE e.course_id = :courseId
			)
				        """, nativeQuery = true)
	List<User> findUsersByCourseIdNotAndRole(@Param("courseId") Long courseId);

	@Query(value = "SELECT * FROM users where user_name IN (SELECT user_id FROM enrol where course_id =?1 AND progress='100')", nativeQuery = true)
	List<User> getUserByPreCourseId(Long courseId);

	User findByUserNameAndUserStatus(String username, int i);

}
