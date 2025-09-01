package com.working.jobms.Job;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long jobID;
	private String title;
	private String description;
	private String location;
	private String minSalary;
	private String maxSalary;
	private Long companyId;
	
	
	
	public Job() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Job(Long jobID, String title, String description, String location, String minSalary, String maxSalary,
			Long companyId) {
		super();
		this.jobID = jobID;
		this.title = title;
		this.description = description;
		this.location = location;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.companyId = companyId;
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

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}


	
	

}
