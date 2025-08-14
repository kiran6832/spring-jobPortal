package com.example.zidio.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.zidio.dtos.JobResponse;
import com.example.zidio.entitys.Job;
import com.example.zidio.entitys.Recruiter;

public interface JobRepository extends JpaRepository<Job, Long> {
	Collection<JobResponse> findByIsActiveTrue();
	List<Job> findByRecruiter(Recruiter recruiter);

}
