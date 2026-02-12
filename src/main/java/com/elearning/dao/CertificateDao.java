package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.Certificate;

public interface CertificateDao extends JpaRepository<Certificate,Long>{

	Certificate findBycertificateId(String unqueId);
	@Query(value = "SELECT * FROM certificate WHERE user_name=?1", nativeQuery=true)
	List<Certificate> getCertificateByuserName(String userName);
	
	@Query(value = "SELECT * FROM certificate WHERE certificate_id=?1", nativeQuery=true)
	Certificate getCertificateBycertificateId(String certificateId);
	
	@Query(value = "SELECT * FROM certificate WHERE complation_date >= ?1 order by complation_date desc", nativeQuery = true)
	List<Certificate> getByRange(String date);
	
	@Query(value = "SELECT * FROM certificate WHERE complation_date LIKE %?1%", nativeQuery = true)
	List<Certificate> getByDateAdded(String date);
	
	@Query(value = "SELECT * FROM certificate WHERE complation_date BETWEEN ?1 and ?2 order by complation_date desc", nativeQuery = true)
	List<Certificate> getBetweenDateRange(String startDate, String endDate);
	
}

