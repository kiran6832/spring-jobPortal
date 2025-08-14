package com.example.zidio.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.zidio.dtos.JobResponse;
//import com.example.zidio.entitys.Job;
import com.example.zidio.repository.JobRepository;

import java.util.Collection;
//import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentJobController {

    @Autowired
    private JobRepository jobRepository;

    @GetMapping("/jobs")
    public ResponseEntity<Collection<JobResponse>> getAllActiveJobs() {
        return ResponseEntity.ok(jobRepository.findByIsActiveTrue());
    }
}
