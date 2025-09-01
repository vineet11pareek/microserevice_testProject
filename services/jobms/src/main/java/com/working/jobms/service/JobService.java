package com.working.jobms.service;

import java.util.List;

import com.working.jobms.DTO.JobDTO;
import com.working.jobms.Job.Job;



public interface JobService {
	
	public List <JobDTO> getAllJobs();
	public void createJob(Job job);
	public JobDTO getJob(long id);
	public boolean removeJob(long id);
	public boolean updateJob(long id,Job job);

}
