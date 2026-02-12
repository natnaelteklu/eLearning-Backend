package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.entity.Feedback;

public interface FeedbackDao extends JpaRepository<Feedback,Long> {

	List<Feedback> findBystatus(int status);

}
