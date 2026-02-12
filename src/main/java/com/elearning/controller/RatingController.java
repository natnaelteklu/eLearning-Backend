package com.elearning.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.elearning.entity.Rating;
import com.elearning.service.RatingService;

@RestController

@CrossOrigin()
public class RatingController {

	@Autowired
	private RatingService ratingService;

    @PostMapping("/addRating")
    public ResponseEntity<String> registerSubscriber(@RequestBody Rating rating) {
    	Rating checkAppending = ratingService.getByAppending(rating.getAppending());
    	
    	if(checkAppending==null) {
    		ratingService.addRating(rating);
    	 return new ResponseEntity<>(HttpStatus.OK);
    	}
    	else
    		return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
    @GetMapping("/countRating")
    public Long countRating() {
    	return ratingService.countRating();
    }
    @GetMapping({"/getRating/{id}"})
    public List<Rating> getCourses(@PathVariable("id") String id){
        return ratingService.getRating(id);
    }
}
