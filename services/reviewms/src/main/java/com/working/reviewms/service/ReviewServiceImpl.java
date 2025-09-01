package com.working.reviewms.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.working.reviewms.DTO.ReviewDTO;
import com.working.reviewms.Review.Review;
import com.working.reviewms.clients.CompanyClient;
import com.working.reviewms.external.Company;

@Service
public class ReviewServiceImpl implements ReviewService {

	@Autowired
	private ReviewRepository reviewRepo;
	@Autowired
	private CompanyClient companyClient;
	
	

	@Override
	public List<ReviewDTO> getAllReview(long companyId) {
		List<Review> reviews = reviewRepo.findByCompanyId(companyId);
		
		return reviews.stream().map(review -> getReviewWithCompanyDTO(review.getCompanyId(),review)).collect(Collectors.toList());
	}
	
	private ReviewDTO getReviewWithCompanyDTO(long companyId, Review review) {
//		Company company = restTemp.getForObject("http://COMPANY-MICROSERVICES/company/getCompanyById/" + companyId,
//				Company.class);
		Company company = companyClient.getCompany(companyId);
		ReviewDTO reviewWithCompanyDTO = new ReviewDTO(review.getReviewId(),review.getName(),review.getDescription(),review.getReviewStar(),review.getCompanyId(),company);
		return reviewWithCompanyDTO;
	}


	@Override
	public boolean createReview(long companyId, Review review) {
		if(companyId !=0 && review !=null) {
			review.setCompanyId(companyId);
			reviewRepo.save(review);
			return true;
		}else {
			return false;
		}
		
	}


	@Override
	public Review getReview(long reviewId) {
		Review review = reviewRepo.findById(reviewId).orElse(null);
		return review;
		
	}


	@Override
	public boolean removeReview(long reviewId) {

		if (reviewId != 0) {
			reviewRepo.deleteById(reviewId);
			return true;
		}
		return false;

	}


	@Override
	public boolean updateReview(long reviewId, Review updatedReview) {
		Review review = reviewRepo.findById(reviewId).orElse(null);
		if(reviewId !=0 && review != null ) {
			review.setCompanyId(updatedReview.getCompanyId());
			review.setDescription(updatedReview.getDescription());
			review.setName(updatedReview.getName());
			review.setReviewStar(updatedReview.getReviewStar());
			reviewRepo.save(review);
			return true;
			}
		return false;
		
		
	}

}
