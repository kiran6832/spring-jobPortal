
package com.example.zidio.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.zidio.dtos.StudentProfileDTO;
import com.example.zidio.entitys.Student;
import com.example.zidio.repository.StudentRepository;

import java.io.IOException;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;
    
    @Autowired
    private ImageUploadService imageuploadService;

  
    public Student getLoggedInStudent() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        return studentRepo.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found for email: " + email));
    }

   
    public StudentProfileDTO getProfileForLoggedInUser() {
        Student s = getLoggedInStudent();

        StudentProfileDTO dto = new StudentProfileDTO();
        dto.setName(s.getName());
        dto.setEmail(s.getUser().getEmail());
        dto.setPhone(s.getPhone());
        dto.setCollege(s.getCollege());
        dto.setBranch(s.getBranch());
        dto.setYearOfPassing(s.getYearOfPassing());
        dto.setResumeUrl(s.getResumeUrl());
        dto.setProfilePictureUrl(s.getProfilePictureUrl());

        return dto;
    }

   
    public String updateProfileForLoggedInUser(StudentProfileDTO dto) {
        Student s = getLoggedInStudent();

        s.setName(dto.getName());
        s.setPhone(dto.getPhone());
        s.setCollege(dto.getCollege());
        s.setBranch(dto.getBranch());
        s.setYearOfPassing(dto.getYearOfPassing());

        studentRepo.save(s);
        return "Profile updated successfully";
    }

    // ✅ Upload resume for logged-in user
    public String uploadResumeForLoggedInUser(MultipartFile file) throws IOException {
        Student student = getLoggedInStudent();

        // Replace this with cloud/local file system upload as needed
        String fileUrl = imageuploadService.uploadFile(file);
        student.setResumeUrl(fileUrl);
        studentRepo.save(student);

        return "Resume uploaded";
    }

    // ✅ Upload profile picture for logged-in user
    public String uploadProfilePictureForLoggedInUser(MultipartFile file) throws IOException {
        Student student = getLoggedInStudent();

        // Replace this with actual upload logic
        String imageUrl = imageuploadService.uploadFile(file);

        student.setProfilePictureUrl(imageUrl);
        studentRepo.save(student);

        return "Profile picture uploaded";
    }
}
