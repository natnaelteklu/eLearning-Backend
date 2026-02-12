package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.elearning.entity.Attendance;
@Repository
public interface LiveClassAttendanceDao extends JpaRepository<Attendance,Long>  {
	@Query(value = "SELECT * FROM attendance where class_id=?1", nativeQuery=true)
	 List<Attendance> findByclassId(Long id);

	List<Attendance> findByuserId(String userName);

}
