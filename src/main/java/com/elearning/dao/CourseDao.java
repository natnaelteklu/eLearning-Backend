package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.dao.EnrolDao.EnrollByCourseCount;
import com.elearning.entity.Course;

public interface CourseDao extends JpaRepository<Course, Long>{

	 Course getBytitle(String title);
	 
	 @Query(value="SELECT count(*) FROM course WHERE status=?1", nativeQuery = true)
	 Long getBystatus(String status);

	 @Query(value="SELECT count(*) FROM course WHERE pre_course !='None'", nativeQuery = true)
	 Long getBypreCourse();

	 Course getById(long id);
	

	 @Query(value="SELECT * FROM course WHERE status='Active' AND is_free_course= 'Yes'", nativeQuery = true)
   	 List<Course> getActiveCourses();
     
	 @Query(value="SELECT * FROM course WHERE status='Active' AND is_free_course= 'Yes' AND (title LIKE %?1% OR meta_keywords LIKE %?1%)", nativeQuery = true)
	 List<Course> getCourseBySearchKey(String searchKey);
	 
	 @Query(value="SELECT * FROM course WHERE category_id=?1 AND status='Active'", nativeQuery = true)
	 List<Course> findBycategoryId(String catId);
	 
	 @Query(value = "SELECT COUNT(*) as total, user_id as userId FROM course GROUP BY user_id", nativeQuery=true)
		List<TrainerByCourseCount> countCourseByUid();
		public static interface TrainerByCourseCount {
		     String getTotal();
		     String getUserId();
		  }
		
	List<Course> findByuser_UserName(String userId);

	List<Course> findBystatus(String status);

	@Query(value="SELECT * FROM course WHERE status=?1 and user_id=?2", nativeQuery = true)
   	List<Course> selectCourseByStatusandTrainer(String status, String userName);

   @Query(value="SELECT * FROM course WHERE category_id=?1 and user_id=?2", nativeQuery = true)
   List<Course> getCourseByCategoryandUserName(String catid, String userName);

   @Query(value="SELECT count(*) FROM course WHERE pre_course is not null AND user_id=?1", nativeQuery = true)
	 Long getBypreCourseandTrainer(String trainerId);
}
