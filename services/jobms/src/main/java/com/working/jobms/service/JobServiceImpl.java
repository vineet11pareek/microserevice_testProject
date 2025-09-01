package com.working.jobms.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.working.jobms.DTO.JobDTO;
import com.working.jobms.Job.Job;
import com.working.jobms.clients.CompanyClient;
import com.working.jobms.clients.ReviewClient;
import com.working.jobms.external.Company;
import com.working.jobms.external.Review;
import com.working.jobms.mapper.JobMapper;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@Service
public class JobServiceImpl implements JobService {
	
	/*
	 * @Autowired JobRepository jobRepository;
	 */
	
	@Autowired
	JobRepository jobRepository;
	@Autowired
	RestTemplate restTemp;
	@Autowired
	CompanyClient companyClient;
	@Autowired
	ReviewClient reviewClient;
	

	@Override
	//@CircuitBreaker(name = "companyBreaker",fallbackMethod = "companyBreakerFallback")
	@RateLimiter(name = "companyBreaker",fallbackMethod = "companyBreakerFallback")
	public List<JobDTO> getAllJobs() {
		List<Job> jobs = jobRepository.findAll();
	
		return jobs.stream().map(this::getJobWithCompanyDTO).collect(Collectors.toList());
	}
	
	public List<String> companyBreakerFallback(Exception e) {
		List<String> errorList = new ArrayList<String>();
		errorList.add("Company service down");
		return errorList;
	}
	
	private JobDTO getJobWithCompanyDTO(Job job) {
		Company company = companyClient.getCompany(job.getCompanyId());
		List<Review> reviews = reviewClient.getReviews(job.getCompanyId());
		JobDTO jobWithCompanyDTO = JobMapper.jobWithCompanyDTOMapper(job, company, reviews);
		return jobWithCompanyDTO;
	}

	@Override
	public void createJob(Job job) {
		jobRepository.save(job);

	}

	@Override
	public JobDTO getJob(long id) {
		try {
			Job job = jobRepository.findById(id).orElse(null);
			return getJobWithCompanyDTO(job);
		} catch (Exception e) {
			return null;
		}

	}

	@Override
	public boolean removeJob(long id) {
		try {
			jobRepository.deleteById(id);
			return true;
		} catch (Exception e) {
			return false;
		}

	}

	@Override
	public boolean updateJob(long id, Job newJob) {
		Optional<Job> jobOptional = jobRepository.findById(id);
		if (jobOptional.isPresent()) {
			Job job = jobOptional.get();
			job.setDescription(newJob.getDescription());
			job.setLocation(newJob.getLocation());
			job.setMaxSalary(newJob.getMaxSalary());
			job.setMinSalary(newJob.getMinSalary());
			job.setTitle(newJob.getTitle());
			jobRepository.save(job);
			return true;

		}
		return false;
	}

}
