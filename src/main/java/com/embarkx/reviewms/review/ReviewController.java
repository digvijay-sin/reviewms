package com.embarkx.reviewms.review;

import java.util.List;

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

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    
	
	private ReviewService reviewService;	
	
	public ReviewController(ReviewService reviewService) {		
		this.reviewService = reviewService;		
			
	}

	@GetMapping
	public ResponseEntity<List<Review>> getAllReviews(@RequestParam Long companyId){
		return new ResponseEntity<>(reviewService.getAllReviews(companyId), HttpStatus.OK);
	}	
	
	@PostMapping
	public ResponseEntity<String> createReview(@RequestParam Long companyId, @RequestBody Review review){			
			if(reviewService.createReview(companyId, review)) {
				return new ResponseEntity<>("Review added successfully",HttpStatus.OK);				
			}
			return new ResponseEntity<>("Review not added",HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{reviewId}")
	public ResponseEntity<String> deleteReview(@PathVariable Long reviewId){
		if(reviewService.deleteReview(reviewId)) {
			return new ResponseEntity<>("Review deleted Successfully", HttpStatus.NO_CONTENT);	
		}else {
			return new ResponseEntity<>("Review Not Found", HttpStatus.NOT_FOUND );
		}
	}
	
	@GetMapping("/{reviewId}")
	public ResponseEntity<Review> getReview(@RequestParam Long companyId, @PathVariable Long reviewId){
		Review review = reviewService.getReviewById(companyId, reviewId);
		if(review!=null) {
			return new ResponseEntity<>(review, HttpStatus.OK);
		}
		return new ResponseEntity<>(review, HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/{reviewId}")
	public ResponseEntity<String> updateReview(@RequestParam Long companyId, @PathVariable Long reviewId, @RequestBody Review review) {
		
		boolean isReviewed = reviewService.updateReview(companyId, reviewId, review);
		if(isReviewed) {
			return new ResponseEntity<>("updated succesfully", HttpStatus.OK);
		}
		return new ResponseEntity<>("review not udpated", HttpStatus.NOT_FOUND);		
	}
	

}
