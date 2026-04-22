package com.example.BS.HRMS.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BS.HRMS.entity.UserTask;
import com.example.BS.HRMS.repository.UserTaskRepository;

@Service
public class UserTaskService {

    @Autowired
    private UserTaskRepository userTaskRepository;

    public List<UserTask> getAllTasksByUser(Long userId) {
        return userTaskRepository.findByUserId(userId);
    }

    public List<UserTask> getTasksByUserAndStatus(Long userId, String status) {
        return userTaskRepository.findByUserIdAndStatus(userId, status);
    }

    public UserTask createTask(Long userId, UserTask userTask) {
        userTask.setUserId(userId);
        if (userTask.getStatus() == null || userTask.getStatus().isBlank()) userTask.setStatus("To Do");
        if (userTask.getPriority() == null || userTask.getPriority().isBlank()) userTask.setPriority("Medium");
        if (userTask.getDue() == null || userTask.getDue().isBlank()) userTask.setDue("TBD");
        userTask.setProgress(0);
        userTask.setComments(0);
        return userTaskRepository.save(userTask);
    }

    public UserTask updateTask(Long taskId, UserTask updatedTask) {
        UserTask existing = userTaskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found: " + taskId));
        existing.setStatus(updatedTask.getStatus());
        existing.setPriority(updatedTask.getPriority());
        existing.setProgress(Math.min(100, Math.max(0, updatedTask.getProgress())));
        existing.setComments(updatedTask.getComments());
        return userTaskRepository.save(existing);
    }

    public Optional<UserTask> getTaskById(Long taskId) {
        return userTaskRepository.findById(taskId);
    }

    public void deleteTask(Long taskId) {
        userTaskRepository.deleteById(taskId);
    }
}