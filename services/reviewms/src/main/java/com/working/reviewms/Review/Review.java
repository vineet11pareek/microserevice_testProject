package com.working.reviewms.Review;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Review {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long reviewId;
	private String name;
	private String description;
	private double reviewStar;
	private Long companyId;
	public Review() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public Review(long reviewId, String name, String description, double reviewStar, Long companyId) {
		super();
		this.reviewId = reviewId;
		this.name = name;
		this.description = description;
		this.reviewStar = reviewStar;
		this.companyId = companyId;
	}


	public long getReviewId() {
		return reviewId;
	}
	public void setReviewId(long reviewId) {
		this.reviewId = reviewId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getReviewStar() {
		return reviewStar;
	}
	public void setReviewStar(double reviewStar) {
		this.reviewStar = reviewStar;
	}


	public Long getCompanyId() {
		return companyId;
	}


	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}


	@Override
	public String toString() {
		return "Review [reviewId=" + reviewId + ", name=" + name + ", description=" + description + ", reviewStar="
				+ reviewStar + ", companyId=" + companyId + "]";
	}



}
