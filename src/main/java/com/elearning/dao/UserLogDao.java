package com.elearning.dao;

import java.util.List;

import jakarta.persistence.QueryHint;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

import com.elearning.entity.UserLog;

public interface UserLogDao extends JpaRepository<UserLog,Long>{

	
	 @Query(value="SELECT * FROM user_log WHERE date_time LIKE %?1% order by date_time desc", nativeQuery = true)
	 @QueryHints({
	     @QueryHint(name = "org.hibernate.readOnly", value = "true"),
	     @QueryHint(name = "org.hibernate.fetchSize", value = "50"),
	     @QueryHint(name = "org.hibernate.cacheable", value = "true"),
	     @QueryHint(name = "jakarta.persistence.cache.retrieveMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.cache.storeMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.query.timeout", value = "2000")
	 })
	 
   	 List<UserLog> getByDate(String date);
 
	 @Query(value="SELECT * FROM user_log order by date_time desc", nativeQuery = true)
	 @QueryHints({
	     @QueryHint(name = "org.hibernate.readOnly", value = "true"),
	     @QueryHint(name = "org.hibernate.fetchSize", value = "50"),
	     @QueryHint(name = "org.hibernate.cacheable", value = "true"),
	     @QueryHint(name = "jakarta.persistence.cache.retrieveMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.cache.storeMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.query.timeout", value = "2000")
	 })
	 List<UserLog> getAllActivity();
	 
	 @Query(value="SELECT * FROM user_log WHERE date_time >= ?1 order by date_time desc", nativeQuery = true)
	 @QueryHints({
	     @QueryHint(name = "org.hibernate.readOnly", value = "true"),
	     @QueryHint(name = "org.hibernate.fetchSize", value = "50"),
	     @QueryHint(name = "org.hibernate.cacheable", value = "true"),
	     @QueryHint(name = "jakarta.persistence.cache.retrieveMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.cache.storeMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.query.timeout", value = "2000")
	 })
   	 List<UserLog> getByRange(String date);

	 @Query(value="SELECT * FROM user_log WHERE date_time BETWEEN ?1 and ?2 order by date_time desc", nativeQuery = true)
	 @QueryHints({
	     @QueryHint(name = "org.hibernate.readOnly", value = "true"),
	     @QueryHint(name = "org.hibernate.fetchSize", value = "50"),
	     @QueryHint(name = "org.hibernate.cacheable", value = "true"),
	     @QueryHint(name = "jakarta.persistence.cache.retrieveMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.cache.storeMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.query.timeout", value = "2000")
	 })
   	 List<UserLog> getBetweenDateRange(String startDate, String endDate);


	@Query(value="SELECT * FROM user_log WHERE date_time LIKE %?2% and user_id=?1 order by date_time desc", nativeQuery = true)
	@QueryHints({
	     @QueryHint(name = "org.hibernate.readOnly", value = "true"),
	     @QueryHint(name = "org.hibernate.fetchSize", value = "50"),
	     @QueryHint(name = "org.hibernate.cacheable", value = "true"),
	     @QueryHint(name = "jakarta.persistence.cache.retrieveMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.cache.storeMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.query.timeout", value = "2000")
	 })
   	List<UserLog> getByuserNameandDate(String userName, String date);
	
	@Query(value="SELECT * FROM user_log WHERE date_time >= ?2 and user_id=?1 order by date_time desc", nativeQuery = true)
	@QueryHints({
	     @QueryHint(name = "org.hibernate.readOnly", value = "true"),
	     @QueryHint(name = "org.hibernate.fetchSize", value = "50"),
	     @QueryHint(name = "org.hibernate.cacheable", value = "true"),
	     @QueryHint(name = "jakarta.persistence.cache.retrieveMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.cache.storeMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.query.timeout", value = "2000")
	 })
  	List<UserLog> getByuserNameandDateRange(String userName,String date);


	@Query(value="SELECT * FROM user_log WHERE user_id=?1 order by date_time desc", nativeQuery = true)
	@QueryHints({
	     @QueryHint(name = "org.hibernate.readOnly", value = "true"),
	     @QueryHint(name = "org.hibernate.fetchSize", value = "50"),
	     @QueryHint(name = "org.hibernate.cacheable", value = "true"),
	     @QueryHint(name = "jakarta.persistence.cache.retrieveMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.cache.storeMode", value = "USE"),
	     @QueryHint(name = "jakarta.persistence.query.timeout", value = "2000")
	 })
  	List<UserLog> getActivityByUserName(String userName);
	 
}
