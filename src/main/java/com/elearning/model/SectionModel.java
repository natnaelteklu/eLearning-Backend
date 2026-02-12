package com.elearning.model;

import org.springframework.beans.BeanUtils;

import com.elearning.entity.Section;

public class SectionModel {

	private long id;
	private String title;
	private long courseId;
	private String orders;
	
	public SectionModel() {
		super();
		}
	
	public SectionModel(Section section) {
        BeanUtils.copyProperties(section, this);
        if (section.getCourse() != null) {
           this.courseId =section.getCourse().getId();
        }
    }
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Long getCourseId() {
		return courseId;
	}
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	public String getOrders() {
		return orders;
	}
	public void setOrders(String orders) {
		this.orders = orders;
	}
	
	
}
