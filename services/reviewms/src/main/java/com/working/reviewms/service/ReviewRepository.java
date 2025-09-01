package com.working.reviewms.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.working.reviewms.Review.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

	List<Review> findByCompanyId(Long companyId);

}
