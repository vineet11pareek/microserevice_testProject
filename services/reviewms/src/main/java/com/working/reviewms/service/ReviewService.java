package com.working.reviewms.service;

import java.util.List;

import com.working.reviewms.DTO.ReviewDTO;
import com.working.reviewms.Review.Review;

public interface ReviewService {
	
	public List<ReviewDTO> getAllReview(long companyId);
	public boolean createReview(long companyId, Review review);
	public Review getReview(long reviewId);
	public boolean removeReview(long reviewId);
	public boolean updateReview(long reviewId, Review review);

}
