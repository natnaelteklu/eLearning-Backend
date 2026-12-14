package com.elearning.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import org.springframework.beans.BeanUtils;

import com.elearning.model.SectionModel;
import com.fasterxml.jackson.annotation.JsonIgnore;


/**
 * The persistent class for the "SECTION" database table.
 * 
 */
@Entity
@Table(name="SECTION")
@NamedQuery(name="Section.findAll", query="SELECT s FROM Section s")
public class Section implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String orders;

	private String title;

	//bi-directional many-to-one association to Lesson
	@JsonIgnore
	@OneToMany(mappedBy="section",cascade = {CascadeType.REMOVE})
	private List<Lesson> lessons;
	
	private String createdAt;

	//bi-directional many-to-one association to Course
	@ManyToOne
	private Course course;

	public Section() {
	super();
	}
	
	public Section(SectionModel sectionModel) {
		BeanUtils.copyProperties(sectionModel, this);
		Course course = new Course();
		course.setId(sectionModel.getCourseId());
		this.setCourse(course);
	}
	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getOrders() {
		return this.orders;
	}
	
	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public void setOrders(String orders) {
		this.orders = orders;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<Lesson> getLessons() {
		return this.lessons;
	}

	public void setLessons(List<Lesson> lessons) {
		this.lessons = lessons;
	}

	public Lesson addLesson(Lesson lesson) {
		getLessons().add(lesson);
		lesson.setSection(this);

		return lesson;
	}

	public Lesson removeLesson(Lesson lesson) {
		getLessons().remove(lesson);
		lesson.setSection(null);

		return lesson;
	}

	public Course getCourse() {
		return this.course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

}