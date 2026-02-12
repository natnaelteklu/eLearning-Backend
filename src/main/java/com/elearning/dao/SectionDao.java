package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.Section;

public interface SectionDao extends JpaRepository<Section,Long>{

	Section getSectionByTitleAndCourse_Id(String title,Long courseId);

	Section getById(Long id);
	 
	@Query(value="SELECT * from section where course_id=?1 order by created_at asc", nativeQuery = true)
	  List<Section> getSectionById(Long id);
	
	
	@Query(value="SELECT count(*) as total,course_id as courseId FROM section GROUP by course_id", nativeQuery = true)
	  List<SectionCountByCourseId> getSectionCountByCourseId();
	public static interface SectionCountByCourseId {

	     String getTotal();

	     String getCourseId();

	  }
	
}
