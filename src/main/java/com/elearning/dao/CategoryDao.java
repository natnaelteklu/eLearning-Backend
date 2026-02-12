package com.elearning.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.entity.CourseCategory;

public interface CategoryDao extends JpaRepository<CourseCategory, Integer> {

	CourseCategory getBycatTitle(String catTitle);

	CourseCategory getById(int id);

}
