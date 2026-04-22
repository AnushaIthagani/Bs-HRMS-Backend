package com.example.BS.HRMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.BS.HRMS.service.FaceService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FaceController {

    @Autowired
    private FaceService faceService;

    @PostMapping("/upload-face")
    public ResponseEntity<?> uploadFace(
            @RequestParam("files") List<MultipartFile> files,
            @RequestParam("empId") String empId) {

        String response = faceService.saveFaces(empId, files);

        if (response.equals("success")) {
            return ResponseEntity.ok("Faces uploaded successfully");
        } else {
            return ResponseEntity.badRequest().body("Upload failed");
        }
    }
}