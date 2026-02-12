package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.Lesson;
import com.elearning.model.LessonModel;

public interface LessonDao extends JpaRepository<Lesson, Long> {

	Lesson getByLessonTitle(String title);

	Lesson getById(Long id);

	@Query(value = "SELECT * FROM lesson WHERE lesson_title=?1 and section_id=?2", nativeQuery = true)
	Lesson getBylessonTitleAndSectionId(String title, Long sectionid);

	@Query(value = "SELECT * FROM lesson WHERE course_id=?1 order by created_at asc", nativeQuery = true)
	List<Lesson> getBycoursesId(Long id);

	@Query(value = "SELECT count(*) as total,course_id as courseId FROM lesson GROUP by course_id", nativeQuery = true)
	List<LessonByCourseCount> findByNativeQuery();

	public static interface LessonByCourseCount {

		String getTotal();

		String getCourseId();

	}

	Lesson getByattachment(String filename);

	@Query(value = "SELECT * FROM lesson WHERE section_id=?1 order by id asc", nativeQuery = true)
	List<Lesson> findBysectionId(Long id);

	@Query(value = "SELECT * FROM lesson WHERE lesson_type=?1 and course_id=?2 order by id asc", nativeQuery = true)
	Lesson getByLessonTypeandCid(String lessonType, Long courseId);

	List<LessonModel> findByLessonType(String type);

	@Query(value = "select id from LESSON where lesson_type = ?1 and course_id=?2", nativeQuery = true)
	List<Long> findByLessonTypeAndCourseId(String quiz, long courseId);

}
