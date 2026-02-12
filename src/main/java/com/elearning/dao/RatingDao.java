package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.entity.Rating;

public interface RatingDao extends JpaRepository<Rating, Long>{

	Rating findByuserName(String userName);

	Rating getByAppending(String appending);

	List<Rating> getByCourseId(String id);

}
