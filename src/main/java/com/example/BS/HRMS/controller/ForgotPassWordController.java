package com.example.BS.HRMS.controller;

import java.util.Collections;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.BS.HRMS.service.OtpService;
import com.example.BS.HRMS.service.UserService;

@RestController
@RequestMapping("/api/otp")
@CrossOrigin(origins = "*")
class ForgotPasswordController {   

    @Autowired
    private OtpService otpService;

    @Autowired
    private UserService userService;

    @PostMapping("/send-otp")
    public ResponseEntity<Map<String, String>> sendOtp(@RequestBody Map<String, String> req) {

        String email = req.get("email");
        String response = otpService.sendOtp(email);

        return ResponseEntity.ok(
                Collections.singletonMap("message", response)
        );
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Map<String, String>> verifyOtp(@RequestBody Map<String, String> req) {

        String email = req.get("email");
        String otp = req.get("otp");

        boolean isValid = otpService.verifyOtp(email, otp);

        if (!isValid) {
            return ResponseEntity.badRequest().body(
                    Collections.singletonMap("error", "Invalid OTP")
            );
        }

        return ResponseEntity.ok(
                Collections.singletonMap("message", "OTP verified")
        );
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(@RequestBody Map<String, String> req) {

        String email = req.get("email");
        String newPassword = req.get("password");

        userService.updatePassword(email, newPassword);

        return ResponseEntity.ok(
                Collections.singletonMap("message", "Password updated")
        );
    }
}