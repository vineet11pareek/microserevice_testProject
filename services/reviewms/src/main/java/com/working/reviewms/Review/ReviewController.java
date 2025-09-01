package com.working.reviewms.Review;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.working.reviewms.DTO.ReviewDTO;
import com.working.reviewms.messaging.ReviewMessageProducer;
import com.working.reviewms.service.ReviewService;


@RestController
@RequestMapping("/review")
public class ReviewController {
	
	@Autowired
	ReviewService reviewService;
	
	@Autowired
	ReviewMessageProducer reviewMessageProducer;
	
	@GetMapping("/getAllReview")
	public ResponseEntity<List<ReviewDTO>> getAllReview(@RequestParam Long companyId){
		return new ResponseEntity<List<ReviewDTO>>(reviewService.getAllReview(companyId),HttpStatus.OK);
	}
	
	@PostMapping("/createReview")
	public ResponseEntity<String> createReview(@RequestParam long companyId,@RequestBody Review review){
		if(reviewService.createReview(companyId, review)) {
			reviewMessageProducer.sendMessage(review);
			return new ResponseEntity<String>("Review Added succesfully", HttpStatus.CREATED);
		}else {
			return new ResponseEntity<String>("Review or company not found", HttpStatus.NOT_FOUND);
		}
		
	}
	
	
	@GetMapping("/getReview/{id}")
	public ResponseEntity<Review> getReviewById(@PathVariable long id){
		return new ResponseEntity<Review>(reviewService.getReview(id),HttpStatus.OK);
	}
	
	@PutMapping("/updateReview/{id}")
	public ResponseEntity<String> updateReview(@PathVariable long id,@RequestBody Review review){
		if(reviewService.updateReview(id, review)) {
			return new ResponseEntity<String>("Review Update succesfully", HttpStatus.CREATED);
		}
		return new ResponseEntity<String>("Review or company not found", HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/removeReview/{id}")
	public ResponseEntity<String> removeReviewById(@PathVariable long id){
		if(reviewService.removeReview(id)) {
			return new ResponseEntity<String>("Review delete succesfully", HttpStatus.OK);
		}
		return new ResponseEntity<String>("Review or company not found", HttpStatus.NOT_FOUND);
	}
	
	@GetMapping("/getAverageRating")
	public double getAverageRating(@RequestParam Long companyId ) {
		List<ReviewDTO> reviewList = reviewService.getAllReview(companyId);
		return reviewList.stream().mapToDouble(ReviewDTO::getReviewStar).average().orElse(0.0);
	}

}
