package com.working.jobms.Job;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.working.jobms.DTO.JobDTO;
import com.working.jobms.service.JobService;

@RestController
@RequestMapping("/job")
public class JobController {
	@Autowired
	JobService jobService;


	@GetMapping("/getAllJobs")
	public ResponseEntity<List<JobDTO>> getAllJob(){
		
		return ResponseEntity.ok(jobService.getAllJobs());
	}
	
	@PostMapping("/createJob")
	public ResponseEntity<String> CreateJob(@RequestBody Job job) {
		jobService.createJob(job);
		return new ResponseEntity<String>("Job Added Successfully",HttpStatus.CREATED);
	}
	
	@GetMapping("/getJob/{id}")
	public ResponseEntity<JobDTO> getJob(@PathVariable long id) {
		if (jobService.getJob(id) != null)
			return new ResponseEntity<>(jobService.getJob(id), HttpStatus.OK);

		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/deleteJob/{id}")
	public ResponseEntity<String> removeJob(@PathVariable long id) {
		System.out.println("check");
		if (jobService.removeJob(id))
			return new ResponseEntity<String>("Job deleted successfully",HttpStatus.OK);

		return new ResponseEntity<String>(HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/updateJob/{id}")
	public ResponseEntity<String> updateJob(@PathVariable long id,@RequestBody Job job) {
		if(jobService.updateJob(id, job))
			return new ResponseEntity<String>("Job Updated successfully",HttpStatus.OK);
		
		return new ResponseEntity<String>(HttpStatus.NOT_FOUND);
		
	}

}
