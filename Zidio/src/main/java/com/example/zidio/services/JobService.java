package com.example.zidio.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.zidio.dtos.JobResponse;
import com.example.zidio.entitys.Job;
import com.example.zidio.entitys.Recruiter;
import com.example.zidio.repository.JobRepository;
import com.example.zidio.repository.RecruiterRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepo;

    @Autowired
    private RecruiterRepository recruiterRepo;
    
    public Recruiter getLoggedInRecruiter() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        return recruiterRepo.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruiter not found for email: " + email));
    }

    public List<JobResponse> getAllActiveJobs() {
        return jobRepo.findByIsActiveTrue().stream().map(job -> {
            JobResponse dto = new JobResponse();
            dto.setId(job.getId());
            dto.setTitle(job.getTitle());
            dto.setDescription(job.getDescription());
            dto.setType(job.getType());
            dto.setActive(job.isActive());
//            dto.setRecruiterName(job.getRecruiter().getCompanyName());
            return dto;
        }).collect(Collectors.toList());
    }

    public Job postJob(Job job) {
      Recruiter recruiter =getLoggedInRecruiter();
        if (recruiter == null) throw new RuntimeException("Recruiter not found");

        job.setRecruiter(recruiter);
        job.setActive(true);
        return jobRepo.save(job);
    }

    public List<Job> getJobsByRecruiter() {
       Recruiter recruiter = getLoggedInRecruiter();
        if (recruiter == null) throw new RuntimeException("Recruiter not found");

        return jobRepo.findByRecruiter(recruiter);
    }
}
