package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.elearning.entity.FeedbackQuestion;

@Repository
public interface FeedbackQuestionDao extends JpaRepository<FeedbackQuestion,Long> {
	
	List<FeedbackQuestion> findByfeedbackId(Long id);
}
