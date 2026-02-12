package com.elearning.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.ExamResultDao;
import com.elearning.dao.LessonDao;
import com.elearning.dao.QuestionDao;
import com.elearning.entity.ExamResult;
import com.elearning.entity.Lesson;
import com.elearning.entity.Question;
import com.elearning.exception.ResourceNotFoundException;
import com.elearning.model.ExamResultModel;

@Service
public class ExamResultService {

	@Autowired
	private ExamResultDao resultDao;

	@Autowired
	private LessonDao lessonDao;

	@Autowired
	private QuestionDao questionDao;

	public ExamResult addExamResult(ExamResult result) {

		Lesson lesson = lessonDao.findById(result.getLesson().getId())
				.orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

		String lessonType = lesson.getLessonType();
		boolean isExam = lessonType != null
				&& (lessonType.equalsIgnoreCase("quiz") || lessonType.equalsIgnoreCase("pre-exam"));

		if (!isExam) {
			throw new ResourceNotFoundException("Exam not submitted, please submit again!");
		}

		List<Question> questions = questionDao.getByquizId(lesson.getId());
		if (questions.isEmpty()) {
			throw new ResourceNotFoundException("Exam not submitted, please submit again!");
		}

		result.setTotalQuestions(questions.size());
		result.setLesson(lesson);

		return resultDao.save(result);
	}

	public ExamResultModel getResultByExamIdandUserIds(Long examId, String userId) {
		ExamResult result = resultDao.findByExamIdandUserId(examId, userId);
		if (result != null) {
			ExamResultModel model = new ExamResultModel(result);
			return model;
		}
		return null;
	}

	public ExamResult getResultByExamIdandUserId(long examId, String userId) {
		ExamResult result = resultDao.findByExamIdandUserId(examId, userId);
		return result;
	}

	public List<ExamResult> findByCourseIdandUsername(long id, String userName) {
		return resultDao.findByCourseIdandUserId(id, userName);
	}

	public List<ExamResultModel> getStudentResult() {
		List<ExamResult> results = resultDao.findAll();
		List<ExamResultModel> models = new ArrayList<>();
		for (ExamResult result : results) {
			ExamResultModel model = new ExamResultModel(result);
			models.add(model);
		}
		return models;
	}

}
