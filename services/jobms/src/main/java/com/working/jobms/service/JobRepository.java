package com.working.jobms.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.working.jobms.Job.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

}
