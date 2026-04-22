package com.example.BS.HRMS.repository;

import com.example.BS.HRMS.entity.UserTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserTaskRepository extends JpaRepository<UserTask, Long> {

    List<UserTask> findByUserId(Long userId);

    List<UserTask> findByUserIdAndStatus(Long userId, String status);
}