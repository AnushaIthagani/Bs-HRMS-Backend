package com.example.BS.HRMS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.BS.HRMS.entity.FaceImage;
import com.example.BS.HRMS.repository.FaceRepository;

@Service
public class FaceService {

    @Autowired
    private FaceRepository faceRepository;

    public String saveFaces(String empId, List<MultipartFile> files) {
        try {
            for (MultipartFile file : files) {

                FaceImage image = new FaceImage();
                image.setEmpId(empId);
                image.setFileName(file.getOriginalFilename());
                image.setFileType(file.getContentType());
                image.setData(file.getBytes());

                faceRepository.save(image);
            }
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "fail";
        }
    }
}