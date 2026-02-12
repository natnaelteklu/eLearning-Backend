package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.ExamResult;

public interface ExamResultDao extends JpaRepository<ExamResult,Long>{

	@Query(value = "SELECT * FROM exam_result WHERE exam_id=?1 and user_id=?2", nativeQuery=true)
	ExamResult findByExamIdandUserId(Long examId, String userId);

	@Query(value = "SELECT * FROM exam_result WHERE course_id=?1 and user_id=?2", nativeQuery=true)
	List<ExamResult> findByCourseIdandUserId(Long id, String userName);

}
