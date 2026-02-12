package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.Survey;
import com.elearning.entity.SurveyResponse;

public interface SurveyResponsesDao extends JpaRepository<SurveyResponse, Long> {

	 @Query(value="SELECT * FROM survey_responses WHERE survey_id=?1 and user_id=?2", nativeQuery = true)
	List<SurveyResponse> getResponseByUserIdandSurveyId(String surveyId, String userName);

	@Query(value="SELECT count(*) as total,response FROM survey_responses WHERE question_id=?1 GROUP BY response", nativeQuery = true)
	List<Responses> getSurveyResponsesByQId(Long id);
	public static interface Responses {
	     String getTotal();
	     String getResponse();
	  }
	
	
	@Query(value="SELECT count(*) as total FROM survey_responses WHERE question_id=?1 GROUP BY question_id", nativeQuery = true)
	int getTotalResponsesByQId(Long id);
}
