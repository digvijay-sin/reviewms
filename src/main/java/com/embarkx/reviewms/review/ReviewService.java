package com.embarkx.reviewms.review;

import java.util.List;


public interface ReviewService {
	public boolean createReview(Long companyId, Review review);
	public boolean deleteReview(Long reviewId);
	public boolean updateReview(Long companyId, Long Id, Review review);
	public Review getReviewById(Long companyId, Long id);
	public List<Review> getAllReviews(Long companyId);   
}
