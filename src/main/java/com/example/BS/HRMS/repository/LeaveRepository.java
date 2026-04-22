package com.example.BS.HRMS.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BS.HRMS.entity.Leave;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    List<Leave> findByEmpId(String empId);

    List<Leave> findByStatus(String status);
}
