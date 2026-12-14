package com.elearning.dao;

import java.util.List;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.elearning.entity.Enrol;

public interface EnrolDao extends JpaRepository<Enrol, Long> {

	@Query(value = "SELECT * FROM enrol WHERE user_id=?1 and course_id=?2", nativeQuery = true)
	Enrol getEnrollByuserIdandcourseId(String userId, long id);

	@Query(value = "SELECT COUNT(*) as total,e.course_id as courseId FROM enrol e GROUP BY e.course_id", nativeQuery = true)
	List<EnrollByCourseCount> countEnrollByCid();

	public static interface EnrollByCourseCount {
		String getTotal();

		String getCourseId();
	}

	@Query(value = "SELECT COUNT(*) as total,e.user_id as userId FROM enrol e GROUP BY e.user_id", nativeQuery = true)
	List<EnrollByUserName> countEnrollByUser();

	public static interface EnrollByUserName {
		String getTotal();

		String getUserId();
	}

	@Query(value = "SELECT count(*) as total,progress as progress FROM enrol where progress is NULL OR progress=100 or progress<100 GROUP BY progress", nativeQuery = true)
	List<EnrollByProgress> countEnrollByProgress();

	public static interface EnrollByProgress {
		String getTotal();

		String getProgress();
	}

	@Query(value = "SELECT * FROM enrol WHERE trainer_id=?1 order by date_added desc", nativeQuery = true)
	List<Enrol> findBytrainerId(String trainerId);

	@Query(value = "SELECT count(*) as total,progress as progress FROM enrol where trainer_id=?1 GROUP BY progress", nativeQuery = true)
	List<EnrollByProgress> countEnrollProgressByTrianerId(String trainerId);

	@Query(value = "SELECT * FROM enrol WHERE date_added LIKE %?1%", nativeQuery = true)
	List<Enrol> getByDateAdded(String date);

	@Query(value = "SELECT * FROM enrol WHERE date_added >= ?1 order by date_added desc", nativeQuery = true)
	List<Enrol> getByRange(String date);

	@Query(value = "SELECT * FROM enrol WHERE date_added LIKE %?2% and trainer_id=?1 order by date_added desc", nativeQuery = true)
	List<Enrol> getEnrolByTrainerandDate(String userName, String date);

	@Query(value = "SELECT * FROM enrol WHERE date_added >= ?2 and trainer_id=?1 order by date_added desc", nativeQuery = true)
	List<Enrol> getEnrolByTrainerAndDateRange(String userName, String date);

	List<Enrol> findByuser_UserName(String traineeId);

	@Query(value = "SELECT * FROM enrol WHERE date_added BETWEEN ?1 and ?2 order by date_added desc", nativeQuery = true)
	List<Enrol> getBetweenDateRange(String startDate, String endDate);

	@Query(value = "SELECT * FROM enrol WHERE date_added BETWEEN ?1 and ?2 and trainer_id=?3 order by date_added desc", nativeQuery = true)
	List<Enrol> getBetweenDateRangeAndTrainer(String startDate, String endDate, String trainerId);

	List<Enrol> findBycourseId(long courseId);

	@Query(value = "SELECT * FROM enrol WHERE user_id=?1  AND trainer_id=?2 order by date_added desc", nativeQuery = true)
	List<Enrol> getByUserIdAndTrainerId(String userId, String trainerId);

	@Query(value = "SELECT * FROM enrol order by date_added desc", nativeQuery = true)
	List<Enrol> getEnrolledData();

	@Query(value = "SELECT * FROM enrol WHERE course_id=?1 AND progress!=100 order by date_added desc", nativeQuery = true)
	List<Enrol> findByCourseId(long courseId);

	@Query(value = "SELECT * FROM enrol WHERE course_id=?1 AND progress!=100 order by date_added desc", nativeQuery = true)
	List<Enrol> findUsersByCourseIdAndProgress(long courseId);

	@Modifying
	@Transactional
	@Query("UPDATE Enrol e SET e.status = 'Expired' WHERE e.expirationDate <= :date and e.progress!=100")
	void markExpiredEnrollments(@Param("date") String date);

	@Query(value = "SELECT * FROM enrol WHERE date_added BETWEEN ?1 and ?2 and status = 'Expired'", nativeQuery = true)
	List<Enrol> getExpiredCourseInTheLastThreeDays(String startDate, String endDate);

	
	boolean existsByUser_UserNameAndCourse_Id(String userId, Long courseId);

	@Query(value = "SELECT * FROM enrol WHERE course_id=?1 AND status=?2 order by date_added desc", nativeQuery = true)
	List<Enrol> findEnrolByCourseIdAndStatus(long courseId, String status);
}
