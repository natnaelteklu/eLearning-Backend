package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.ContactUs;

public interface ContactUsDao extends JpaRepository<ContactUs, Long> {

	@Query(value = "SELECT * FROM contactus order by id DESC", nativeQuery = true)
	public List<ContactUs> findAlls();
}
