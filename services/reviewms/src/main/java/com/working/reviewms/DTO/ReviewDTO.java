package com.working.reviewms.DTO;

import com.working.reviewms.external.Company;

public class ReviewDTO {
	private long reviewId;
	private String name;
	private String description;
	private double reviewStar;
	private Long companyId;
	Company company;
	
	public ReviewDTO(long reviewId, String name, String description, double reviewStar, Long companyId,
			Company company) {
		super();
		this.reviewId = reviewId;
		this.name = name;
		this.description = description;
		this.reviewStar = reviewStar;
		this.companyId = companyId;
		this.company = company;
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

	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	
	

}
