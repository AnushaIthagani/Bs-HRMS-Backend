package com.example.BS.HRMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.BS.HRMS.entity.FaceImage;

import java.util.List;

public interface FaceRepository extends JpaRepository<FaceImage, Long> {

    List<FaceImage> findByEmpId(String empId);
}