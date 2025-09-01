package com.working.jobms.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.working.jobms.external.Review;

@FeignClient(name = "REVIEW-MICROSERVICES",url = "${review-service.url}")
public interface ReviewClient {
	
	@GetMapping("/review/getAllReview")
	List<Review> getReviews(@RequestParam Long companyId);

}
