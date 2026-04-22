package com.example.BS.HRMS.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BS.HRMS.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByEmpId(String empId); // ✅ important
}