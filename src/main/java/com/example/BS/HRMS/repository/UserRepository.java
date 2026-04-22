package com.example.BS.HRMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.BS.HRMS.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    User findByEmpId(String empId);   // ✅ MAIN

    User findByEmail(String email);
}