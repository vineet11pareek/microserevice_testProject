package com.working.jobms.DTO;

import java.util.List;

import com.working.jobms.external.Company;
import com.working.jobms.external.Review;

public class JobDTO {
	private Long jobID;
	private String title;
	private String description;
	private String location;
	private String minSalary;
	private String maxSalary;
	private Company company;
	private List<Review> reviews;
	
	public JobDTO(Long jobID, String title, String description, String location, String minSalary,
			String maxSalary, Company company, List<Review> reviews) {
		super();
		this.jobID = jobID;
		this.title = title;
		this.description = description;
		this.location = location;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.company = company;
		this.reviews = reviews;
	}
	public Long getJobID() {
		return jobID;
	}
	public void setJobID(Long jobID) {
		this.jobID = jobID;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getMinSalary() {
		return minSalary;
	}
	public void setMinSalary(String minSalary) {
		this.minSalary = minSalary;
	}
	public String getMaxSalary() {
		return maxSalary;
	}
	public void setMaxSalary(String maxSalary) {
		this.maxSalary = maxSalary;
	}
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}

	public List<Review> getReviews() {
		return reviews;
	}
	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

}
