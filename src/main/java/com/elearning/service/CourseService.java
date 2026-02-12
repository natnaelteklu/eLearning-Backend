package com.elearning.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.CourseDao;
import com.elearning.dao.CourseDao.TrainerByCourseCount;
import com.elearning.dao.SectionDao;
import com.elearning.entity.Course;
import com.elearning.entity.Section;
import com.elearning.model.CourseModel;

@Service
public class CourseService {

	 
	 @Autowired
	    private CourseDao courseDao;
	 @Autowired
	    private SectionDao sectionDao;
	 

	public Course getByTitle(String title) {
		
		return courseDao.getBytitle(title);
	}

	public String registerNewCourse(Course courseData) {
		 courseDao.save(courseData);
		 return "saved";
		
	}

	public List<CourseModel> getCourses() {
		List<Course> courses = courseDao.findAll();
		List<CourseModel> models = new ArrayList<>();
		for(Course course:courses) {
			CourseModel model = new CourseModel(course);
			models.add(model);
		}
		return models;
	}
   public List<CourseModel> getActiveCourses() {
	   List<Course> courses = courseDao.getActiveCourses();
		List<CourseModel> models = new ArrayList<>();
		for(Course course:courses) {
			CourseModel model = new CourseModel(course);
			models.add(model);
		}
		return models;
		
	}
	public Long countCourse() {
		
		return courseDao.count();
	}

	public Long countActive() {
		
		return courseDao.getBystatus("Active");
	}

	public Long countFree() {
		return courseDao.getBypreCourse();
	}
	public Section addSection(Section section) {
		section.setCreatedAt(LocalDateTime.now().toString());
		return sectionDao.save(section);
		
	}

	public Section getByCourseId(Long courseId,String title) {
		return sectionDao.getSectionByTitleAndCourse_Id(title,courseId);
	}
     public CourseModel getCoursesByIdone(Long id) {
		Course course = courseDao.getById(id);
		if(course != null) {
		CourseModel model = new CourseModel(course);
		return model;
		}
		return null;
		
	}
     public Course getCoursesById(Long id) {
		Course course = courseDao.getById(id);
		return course;
		
	}


	public List<CourseModel> getCoursesByUserId(String userId) {
		 List<Course> courses = courseDao.findByuser_UserName(userId);
			List<CourseModel> models = new ArrayList<>();
			for(Course course:courses) {
				CourseModel model = new CourseModel(course);
				models.add(model);
			}
			return models;
	}

	public void deleteCourse(Long id) {
		courseDao.deleteById(id);
		
	}

	public void saveCourse(Course checkCourse) {
		courseDao.save(checkCourse);
	}

	public List<CourseModel> getCoursesByCategory(String catId) {
		List<Course> courses = courseDao.findBycategoryId(catId);
		List<CourseModel> models = new ArrayList<>();
		for(Course course:courses) {
			CourseModel model = new CourseModel(course);
			models.add(model);
		}
		return models;
	}

	public List<CourseModel> getCourseBySearchKey(String searchKey) {
		List<Course> courses = courseDao.getCourseBySearchKey(searchKey);
		List<CourseModel> models = new ArrayList<>();
		for(Course course:courses) {
			CourseModel model = new CourseModel(course);
			models.add(model);
		}
		return models;
	}

	public List<TrainerByCourseCount> trainerByCourseCount() {
		return courseDao.countCourseByUid();
	}

	public List<CourseModel> selectCourseByTrainer(String userId) {
		List<Course> courses = courseDao.findByuser_UserName(userId);
		List<CourseModel> models = new ArrayList<>();
		for(Course course:courses) {
			CourseModel model = new CourseModel(course);
			models.add(model);
		}
		return models;
	}

	public List<CourseModel> selectCourseByStatus(String status) {
		List<Course> courses = courseDao.findBystatus(status);
		List<CourseModel> models = new ArrayList<>();
		for(Course course:courses) {
			CourseModel model = new CourseModel(course);
			models.add(model);
		}
		return models;
	}

	public List<CourseModel> selectCourseByStatusandUserName(String status, String userName) {
		
		List<Course> courses = courseDao.selectCourseByStatusandTrainer(status,userName);
		List<CourseModel> models = new ArrayList<>();
		for(Course course:courses) {
			CourseModel model = new CourseModel(course);
			models.add(model);
		}
		return models;
	}

	public List<CourseModel> courseByCategoryandUserName(String catid, String userName) {
		List<Course> courses = courseDao.getCourseByCategoryandUserName(catid,userName);
		List<CourseModel> models = new ArrayList<>();
		for(Course course:courses) {
			CourseModel model = new CourseModel(course);
			models.add(model);
		}
		return models;
	}

	public Long countWithoutPreeCourse(String trainerId) {
		return courseDao.getBypreCourseandTrainer(trainerId);
	}

	
}
