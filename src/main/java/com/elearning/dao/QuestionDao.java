package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.Question;

public interface QuestionDao extends JpaRepository<Question, Long>{

	@Query(value = "SELECT * FROM question WHERE quiz_id=?1 order by DBMS_RANDOM.RANDOM", nativeQuery=true)
	List<Question> getByquizId(Long id);

}
