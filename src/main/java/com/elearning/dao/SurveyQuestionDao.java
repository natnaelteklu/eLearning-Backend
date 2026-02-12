package com.elearning.dao;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.entity.SurveyQuestion;
import com.elearning.entity.SurveyResponse;

public interface SurveyQuestionDao extends JpaRepository<SurveyQuestion, Long> {

	SurveyQuestion findByid(Long id);


	List<SurveyQuestion> findBysurveyId(Long id);




	

}
