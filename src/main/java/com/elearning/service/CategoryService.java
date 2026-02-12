package com.elearning.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.CategoryDao;
import com.elearning.entity.CourseCategory;
@Service
public class CategoryService {
	 @Autowired
	    private CategoryDao catDao;
	 
	 
		public CourseCategory addCategory(CourseCategory category) {

			return catDao.save(category);
		}

		public CourseCategory getbyCatTitle(String catTitle) {
			return catDao.getBycatTitle(catTitle);
		}

		public List<CourseCategory> getCategory() {
			
			return catDao.findAll();
		}

		public CourseCategory getCatById(int id) {
			// TODO Auto-generated method stub
			return catDao.findById(id).orElse(null);
		}
		
		public List<CourseCategory> deleteCategory(int id) {
			// TODO Auto-generated method stub
			catDao.deleteById(id);
			return catDao.findAll();
		}

		public CourseCategory getbyId(int id) {
			// TODO Auto-generated method stub
			return catDao.getById(id);
		}

		public CourseCategory updateCategory(CourseCategory catData) {
			
			return catDao.save(catData);
		}
}
