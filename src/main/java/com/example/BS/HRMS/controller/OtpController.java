package com.example.BS.HRMS.controller;

import com.example.BS.HRMS.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class OtpController {

    @Autowired
    private OtpService otpService;

    // Send OTP
    @PostMapping("/send-otp")
    public String sendOtp(@RequestBody Map<String, String> data) {
        return otpService.sendOtp(data.get("email"));
    }

    // Verify OTP
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestBody Map<String, String> data) {
        boolean isValid = otpService.verifyOtp(
                data.get("email"),
                data.get("otp")
        );
        return isValid ? "success" : "invalid";
    }
}