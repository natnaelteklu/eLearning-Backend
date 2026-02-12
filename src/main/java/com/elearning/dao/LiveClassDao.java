package com.elearning.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.entity.LiveClass;

public interface LiveClassDao extends JpaRepository<LiveClass, Long>{

	List<LiveClass> findBycourseId(Long id);

	Optional<LiveClass> findByid(Long id);

}
