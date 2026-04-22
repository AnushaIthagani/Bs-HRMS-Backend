package com.example.BS.HRMS.controller;

import com.example.BS.HRMS.entity.UserProfile;
import com.example.BS.HRMS.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")  // ✅ warning fix
public class UserProfileController {

    @Autowired
    private UserProfileService service;

    @GetMapping("/{empId}")
    public ResponseEntity<?> getProfile(@PathVariable String empId) {
        try {
            UserProfile profile = service.getOrCreate(empId);
            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{empId}/personal")
    public ResponseEntity<?> updatePersonal(
            @PathVariable String empId,
            @RequestBody Map<String, String> body) {
        try {
            UserProfile profile = service.updatePersonal(empId, body);
            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{empId}/photo")
    public ResponseEntity<?> updatePhoto(
            @PathVariable String empId,
            @RequestBody Map<String, String> body) {
        try {
            String base64 = body.get("profilePhoto");
            if (base64 == null || base64.isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Photo is required");
                return ResponseEntity.badRequest().body(error);  // ✅ Map.of warning fix
            }
            service.updatePhoto(empId, base64);
            Map<String, String> success = new HashMap<>();
            success.put("message", "Photo updated successfully");
            return ResponseEntity.ok(success);  // ✅ Map.of warning fix
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}