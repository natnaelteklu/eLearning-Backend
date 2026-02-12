package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.Notification;
public interface NotificationDao extends JpaRepository<Notification, Long>{
	@Query(value = "select * from notification where user_id=?1 order by date_added desc", nativeQuery=true)
	List<Notification>  getByUserId(String username);
	
	
	@Query(value = "select * from notification where user_id=?1  AND noti_status=0 order by date_added desc FETCH FIRST 4 ROWS ONLY", nativeQuery=true)
	List<Notification>  getSomeByUserId(String username);
	
	 @Query(value="SELECT count(*) FROM notification WHERE user_id=?1 AND noti_status=0", nativeQuery = true)
	Long getCountUnseen(String username);
	 @Query(value="SELECT * FROM notification WHERE id=?1", nativeQuery = true)
     Notification getById(Long id);

}

