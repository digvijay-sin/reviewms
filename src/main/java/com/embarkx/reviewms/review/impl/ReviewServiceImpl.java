package com.embarkx.reviewms.review.impl;

import java.util.List;


import org.springframework.stereotype.Service;

import com.embarkx.reviewms.review.Review;
import com.embarkx.reviewms.review.ReviewRepository;
import com.embarkx.reviewms.review.ReviewService;



@Service
public class ReviewServiceImpl implements ReviewService  {

	private ReviewRepository reviewRepository;
	

	public ReviewServiceImpl(ReviewRepository reviewRepository) {
		
		this.reviewRepository = reviewRepository;
		
	}

	@Override
	public boolean deleteReview(Long reviewId) {
		Review review = reviewRepository.findById(reviewId).orElse(null);
		if(review != null) {			
			 reviewRepository.deleteById(reviewId);			 
			return true;
		}		
		return false;
	}

	@Override
	public boolean updateReview(Long companyId, Long id, Review updatedReview) {
		Review review = reviewRepository.findById(id).orElse(null);
		if(review != null) {				
			review.setId(id);
			review.setCompanyId(companyId);
			review.setDescription(updatedReview.getDescription());
			review.setRating(updatedReview.getRating());
			review.setTitle(updatedReview.getTitle());
			reviewRepository.save(review);
			return true;
		}
		return false;
	}

	@Override
	public Review getReviewById(Long companyId, Long id) {
		List<Review> reviews = reviewRepository.findAllReviewsByCompanyId(companyId);
		return reviews.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);		
	}

	@Override
	public List<Review> getAllReviews(Long companyId) {
		List<Review> reviews = reviewRepository.findAllReviewsByCompanyId(companyId);
		return 	reviews;
	}

	@Override
	public boolean createReview(Long companyId, Review review) {
		
		if(review != null && companyId != null) {
			review.setCompanyId(companyId);
			reviewRepository.save(review);
			return true;
		}		
		return false;
	}	
	
	
}
