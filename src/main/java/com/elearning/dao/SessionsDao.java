package com.elearning.dao;


import java.util.List;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.Sessions;

public interface SessionsDao extends JpaRepository<Sessions,Long>{

	@Query(value = "SELECT * from sessions where user_id=?1 and logged_out_at is null order by loggedin_time asc,loggedin_date asc FETCH FIRST 1 ROWS ONLY", nativeQuery=true)
	Sessions findByuserName(String userName);

	@Query(value = "SELECT * from sessions where logged_out_at is null order by loggedin_time desc,loggedin_date desc", nativeQuery=true)
	List<Sessions> getActiveSession();

	@Query(value="SELECT * FROM sessions WHERE loggedin_date LIKE %?1%", nativeQuery = true)
   	List<Sessions> getByDate(String date);

	List<Sessions> findByuserId(String userName);

	@Query(value="SELECT * FROM sessions WHERE loggedin_date >= ?1", nativeQuery = true)
	List<Sessions> getByRange(String date);

	@Query(value="SELECT * FROM sessions WHERE loggedin_date BETWEEN ?1 and ?2", nativeQuery = true)
  	List<Sessions> getBetweenDateRange(String startDate, String endDate);

	@Query(value="SELECT * FROM sessions WHERE loggedin_date LIKE %?2% and user_id=?1", nativeQuery = true)
   	List<Sessions> getByuserIdandDate(String userName, String date);

	@Query(value="SELECT * FROM sessions WHERE loggedin_date >= ?2 and user_id=?1", nativeQuery = true)
  	List<Sessions> getByUserIdandDateRange(String userName, String date);

	@Query(value="SELECT * FROM sessions order by loggedin_date desc", nativeQuery = true)
  	List<Sessions> getAllSessionData();
	
	@Modifying
	@Transactional
	@Query(value = "DELETE from Sessions s where s.loggedOutAt is null")
	void deleteActiveSessions();

}
