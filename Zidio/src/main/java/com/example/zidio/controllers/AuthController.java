package com.example.zidio.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.zidio.dtos.LoginRequest;
import com.example.zidio.dtos.OtpRequest;
import com.example.zidio.dtos.OtpVerificationRequest;
import com.example.zidio.dtos.RegisterRequest;
import com.example.zidio.dtos.ResetPasswordWithOtpRequest;
import com.example.zidio.services.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(userService.register(request));
    }

    @PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request) {
	    String token = userService.authenticateAndGenerateToken(request);
	    return ResponseEntity.ok(Map.of("token", token));
	}

    @PostMapping("/request-otp")
    public ResponseEntity<String> requestOtp(@RequestBody OtpRequest req) {
        return ResponseEntity.ok(userService.sendOtpToEmail(req.getEmail()));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpVerificationRequest req) {
        userService.verifyOtp(req.getEmail(), req.getOtp());
        return ResponseEntity.ok("OTP verified");
    }

    @PostMapping("/reset-password-otp")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordWithOtpRequest req) {
        return ResponseEntity.ok(userService.resetPasswordWithOtp(req.getEmail(), req.getNewPassword()));
    }
}
