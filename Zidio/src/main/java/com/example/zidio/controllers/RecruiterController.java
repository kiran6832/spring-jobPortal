package com.example.zidio.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.zidio.dtos.RecruiterProfileDTO;
import com.example.zidio.services.RecruiterService;

@RestController 
@RequestMapping("/api/recruiter")
public class RecruiterController {
	
	@Autowired
    private RecruiterService recruiterService;

    @GetMapping("/profile")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<RecruiterProfileDTO> getProfileinfo() {
        return ResponseEntity.ok(recruiterService.getProfile());
    }
    
    @PutMapping("/profile")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<String> updateProfile(@RequestBody RecruiterProfileDTO dto) {
        return ResponseEntity.ok(recruiterService.updateProfile( dto));
    }

    @PostMapping("/profile-picture")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<String> uploadProfilePicture(@RequestParam("file") MultipartFile file) throws Exception {
        return ResponseEntity.ok(recruiterService.uploadProfilePicture(file));
    }

}
