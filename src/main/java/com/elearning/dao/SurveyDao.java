package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.entity.Survey;

public interface SurveyDao extends JpaRepository<Survey,Long>{

	Survey findByid(Long id);

	List<Survey> findBystatus(int status);

}
