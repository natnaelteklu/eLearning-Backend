package com.elearning.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.RatingDao;
import com.elearning.entity.Rating;

@Service
public class RatingService {

	@Autowired
	private RatingDao ratingDao;
	
	public Long countRating(){
		
		return ratingDao.count();
	}
	public String addRating(Rating rating) {
		ratingDao.save(rating);
		 return "saved";
		
	}

	public Rating getByAppending(String appending) {
		
		return ratingDao.getByAppending(appending);
	}
	public List<Rating> getRating(String id) {
		return ratingDao.getByCourseId(id);
	}

}
