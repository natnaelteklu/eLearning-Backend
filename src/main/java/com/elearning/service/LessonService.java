package com.elearning.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.LessonDao;
import com.elearning.dao.LessonDao.LessonByCourseCount;
import com.elearning.dao.SectionDao;
import com.elearning.dao.SectionDao.SectionCountByCourseId;
import com.elearning.entity.Lesson;
import com.elearning.entity.LiveClass;
import com.elearning.entity.Section;
import com.elearning.model.LessonModel;
import com.elearning.model.LiveClassModel;
import com.elearning.model.SectionModel;

@Service
public class LessonService {
	@Autowired
	private LessonDao lessonDao;
	@Autowired
	private SectionDao sectionDao;

	public String addLesson(Lesson lessonData) {
		lessonData.setCreatedAt(LocalDateTime.now().toString());
		lessonDao.save(lessonData);
		return "saved";
	}

	public Lesson getByTitle(String title, Long sectionid) {
		return lessonDao.getBylessonTitleAndSectionId(title, sectionid);
	}

	public List<SectionModel> getSections() {
		List<Section> sections = sectionDao.findAll();
		List<SectionModel> models = new ArrayList<>();
		for (Section section : sections) {
			SectionModel model = new SectionModel(section);
			models.add(model);
		}
		return models;
	}

	public List<LessonByCourseCount> getCountByCourseId() {
		return lessonDao.findByNativeQuery();
	}

	public List<SectionModel> getSectionById(Long id) {
		List<Section> sections = sectionDao.getSectionById(id);
		List<SectionModel> models = new ArrayList<>();
		for (Section section : sections) {
			SectionModel model = new SectionModel(section);
			models.add(model);
		}
		return models;
	}

	public List<SectionCountByCourseId> getSectionCountByCourseId() {
		return sectionDao.getSectionCountByCourseId();
	}

	public String deleteSection(Long id) {
		sectionDao.deleteById(id);
		return "Deleted";
	}

	public Section getSectionEdit(Long id) {
		return sectionDao.getById(id);
	}

	public SectionModel getSectionEditFront(Long id) {
		Section section = sectionDao.getById(id);
		if (section != null) {
			SectionModel model = new SectionModel(section);
			return model;
		}
		return null;
	}

	public Section updateSection(Section existingSection) {
		return sectionDao.save(existingSection);
	}

	public List<LessonModel> getLessons() {
		List<Lesson> lessons = lessonDao.findAll();
		List<LessonModel> models = new ArrayList<>();
		for (Lesson lesson : lessons) {
			LessonModel model = new LessonModel(lesson);
			models.add(model);
		}
		return models;
	}

	public LessonModel getLessonsbyId(Long id) {
		Lesson lesson = lessonDao.findById(id).orElse(null);
		if (lesson != null) {
			LessonModel model = new LessonModel(lesson);
			return model;
		}
		return null;
	}

	public Lesson getLessonsbyIdEnroll(Long id) {
		return lessonDao.findById(id).orElse(null);
	}

	public Lesson updateQuiz(Lesson exisitingQuiz) {
		return lessonDao.save(exisitingQuiz);
	}

	public Lesson getQuizEdit(Long id) {
		return lessonDao.getById(id);
	}

	public void deleteLesson(Long id) {
		lessonDao.deleteById(id);
	}

	public List<LessonModel> getLessonsbyCid(Long id) {
		List<Lesson> lessons = lessonDao.getBycoursesId(id);
		List<LessonModel> models = new ArrayList<>();
		for (Lesson lesson : lessons) {
			LessonModel model = new LessonModel(lesson);
			models.add(model);
		}
		return models;
	}

	public Lesson getByAttachment(String filename) {
		return lessonDao.getByattachment(filename);
	}

	public List<LessonModel> getLessonsbySectionId(Long id) {
		List<Lesson> lessons = lessonDao.findBysectionId(id);
		List<LessonModel> models = new ArrayList<>();
		for (Lesson lesson : lessons) {
			LessonModel model = new LessonModel(lesson);
			models.add(model);
		}
		return models;
	}

	public Lesson getByLessonTypeandCId(String lessonType, Long courseId) {
		return lessonDao.getByLessonTypeandCid(lessonType, courseId);
	}

	public List<LessonModel> getLessonsbyType(String type) {
		return lessonDao.findByLessonType(type);
	}

}
