package com.example.zidio.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.zidio.dtos.RecruiterProfileDTO;
import com.example.zidio.entitys.Recruiter;
import com.example.zidio.repository.RecruiterRepository;

import java.io.IOException;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepo;
    @Autowired
    private ImageUploadService imageuploadService;
    
    public Recruiter getLoggedInRecruiter() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        return recruiterRepo.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruiter not found for email: " + email));
    }

    public RecruiterProfileDTO getProfile() {
        Recruiter recruiter = getLoggedInRecruiter();

        RecruiterProfileDTO dto = new RecruiterProfileDTO();
        dto.setEmail(recruiter.getUser().getEmail());
        dto.setCompanyName(recruiter.getCompanyName());
        dto.setCompanyWebsite(recruiter.getCompanyWebsite());
        dto.setProfilePictureUrl(recruiter.getProfilePictureUrl());
        return dto;
    }

    public String updateProfile(RecruiterProfileDTO dto) {
        Recruiter recruiter = getLoggedInRecruiter();
        recruiter.setCompanyName(dto.getCompanyName());
        recruiter.setCompanyWebsite(dto.getCompanyWebsite());
        recruiterRepo.save(recruiter);
        return "Recruiter profile updated";
    }

    public String uploadProfilePicture(MultipartFile file) throws IOException {
        Recruiter recruiter = getLoggedInRecruiter();
        String imageUrl =imageuploadService.uploadFile(file);
        recruiter.setProfilePictureUrl(imageUrl);
        recruiterRepo.save(recruiter);
        return "Profile picture uploaded";
    }
}
