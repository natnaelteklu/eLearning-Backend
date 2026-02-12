package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.FeedbackResponse;

public interface FeedbackResponsesDao extends JpaRepository <FeedbackResponse,Long> {


	
	@Query(value="SELECT *  FROM feedbackresponse f WHERE f.USER_ID=?1 AND f.COURSE_ID = ?2",nativeQuery = true)
	List<FeedbackResponse> getByUserIdAndCourseId(String userId, Long courseId);

	List<FeedbackResponse> findBycourseId(Long id);

	//int getTotalResponsesByQId(Long id);

	

}
