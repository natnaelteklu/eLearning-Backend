package com.elearning.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.elearning.dao.QuestionDao;
import com.elearning.entity.LiveClass;
import com.elearning.entity.Question;
import com.elearning.model.LiveClassModel;
import com.elearning.model.QuestionModel;

@Service
public class QuestionService {

	@Autowired
	private QuestionDao questionDao;
	
	public Question addQuestion(Question question) {
		return questionDao.save(question);
	}

	public List<QuestionModel> getQuestionsByQuizId(Long id) {
		   List<Question> questions = questionDao.getByquizId(id);
			List<QuestionModel> models = new ArrayList<>();
			for(Question question:questions) {
				QuestionModel model = new QuestionModel(question);
				models.add(model);
			}
			return models;
		
	}

	public void deleteQuestionById(Long id) {
		questionDao.deleteById(id);
	}

	public QuestionModel getQuestionsById(Long id) {
		 Question question = questionDao.findById(id).orElse(null);
		 if(question != null) {
		 QuestionModel model = new QuestionModel(question);
		 return model;
		 }
		 return null;
	
	}

	public ResponseEntity<String> updateQuestionById(Long id, QuestionModel question) {
            Question exisitingData = questionDao.findById(id).orElse(null);
            
            if(exisitingData != null) {
                Question quest = new Question(question);
                exisitingData.setCorrectAnswers(quest.getCorrectAnswers());
                exisitingData.setTitle(quest.getTitle());
                exisitingData.setNumberOfOptions(quest.getNumberOfOptions());
                exisitingData.setOptions(quest.getOptions());
            	questionDao.save(exisitingData);
            	
            	return new ResponseEntity<>(HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}

}
