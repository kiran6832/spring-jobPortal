package com.example.zidio.services;

import java.util.Date;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.zidio.config.JwtUtil;
import com.example.zidio.dtos.LoginRequest;
import com.example.zidio.dtos.RegisterRequest;
import com.example.zidio.entitys.Recruiter;
import com.example.zidio.entitys.Student;
import com.example.zidio.entitys.User;
import com.example.zidio.enums.Role;
import com.example.zidio.repository.RecruiterRepository;
import com.example.zidio.repository.StudentRepository;
import com.example.zidio.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private StudentRepository studentRepo;
	@Autowired
	private RecruiterRepository recruiterRepo;
	@Autowired 
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JwtUtil jwtUtil;
	@Autowired
    private AuthenticationManager authenticationManager;
	@Autowired
	private EmailService emailService;
	
	public String register(RegisterRequest req) {
        if (userRepo.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.valueOf(req.getRole().toUpperCase()));
        user.setEnabled(true);
        user = userRepo.save(user);

        if (user.getRole() == Role.STUDENT) {
            Student student = new Student();
            student.setUser(user);
            student.setName(req.getName());
            student.setResumeUrl(req.getResumeUrl());
            studentRepo.save(student);
        } else if (user.getRole() == Role.RECRUITER) {
            Recruiter recruiter = new Recruiter();
            recruiter.setUser(user);
            recruiter.setCompanyName(req.getCompanyName());
            recruiter.setCompanyWebsite(req.getCompanyWebsite());
            recruiterRepo.save(recruiter);
        }

        return "Registered successfully";
    }
	
	
	 public String authenticateAndGenerateToken(LoginRequest request) {
	        Authentication authentication = authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword())
	        );
	        

	        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
	        return jwtUtil.generateToken(userDetails);
	    }
	 
	 public String sendOtpToEmail(String email) {
	        User user = userRepo.findByEmail(email)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

	        String otp = String.valueOf(new Random().nextInt(900000) + 100000); // 6-digit OTP
	        user.setOtpCode(otp);
	        user.setOtpExpiry(new Date(System.currentTimeMillis() + 5 * 60 * 1000)); // 5 min expiry
	        userRepo.save(user);

	        emailService.sendEmail(email,"Otp for password reseting", otp);
	        return "OTP sent to your email.";
	    }

	    public boolean verifyOtp(String email, String otp) {
	        User user = userRepo.findByEmail(email)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

	        if (!otp.equals(user.getOtpCode())) {
	            throw new RuntimeException("Invalid OTP");
	        }

	        if (user.getOtpExpiry().before(new Date())) {
	            throw new RuntimeException("OTP expired");
	        }

	        return true;
	    }
	    

	    public String resetPasswordWithOtp(String email, String newPassword) {
	        User user = userRepo.findByEmail(email)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

	        user.setPassword(passwordEncoder.encode(newPassword));
	        user.setOtpCode(null);
	        user.setOtpExpiry(null);
	        userRepo.save(user);

	        return "Password reset successfully.";
	    }




}
