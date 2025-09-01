package com.working.jobms.mapper;

import java.util.List;

import com.working.jobms.DTO.JobDTO;
import com.working.jobms.Job.Job;
import com.working.jobms.external.Company;
import com.working.jobms.external.Review;

public class JobMapper {
	public static JobDTO jobWithCompanyDTOMapper(Job job,Company company,List<Review> reviews) {
		JobDTO jobWithCompanyDTO = new JobDTO(job.getJobID(), job.getTitle(), job.getDescription(), job.getLocation(), job.getMinSalary(), job.getMaxSalary(), company,reviews);
		return jobWithCompanyDTO;
	}

}
