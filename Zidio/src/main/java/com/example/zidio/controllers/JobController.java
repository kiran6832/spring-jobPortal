package com.example.zidio.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.zidio.entitys.Job;
import com.example.zidio.services.JobService;

@RestController
@RequestMapping("/api/recruiter")
public class JobController {
	
	 @Autowired
	    private JobService jobService;

	    @PostMapping("/jobs")
	    public ResponseEntity<Job> postJob(@RequestBody Job job) {
	        return ResponseEntity.ok(jobService.postJob(job));
	    }

	    @GetMapping("/jobs")
	    public ResponseEntity<List<Job>> getMyJobs() {
	        return ResponseEntity.ok(jobService.getJobsByRecruiter());
	    }

}
