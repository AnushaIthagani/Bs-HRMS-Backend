package com.example.BS.HRMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BS.HRMS.entity.UserTask;
import com.example.BS.HRMS.service.UserTaskService;

@RestController
@RequestMapping("/api/users/{userId}/tasks")
@CrossOrigin(origins = "*")
public class UserTaskController {

    @Autowired
    private UserTaskService userTaskService;

    @GetMapping
    public List<UserTask> getTasks(
            @PathVariable Long userId,
            @RequestParam(required = false) String status) {
        if (status != null && !status.isBlank()) {
            return userTaskService.getTasksByUserAndStatus(userId, status);
        }
        return userTaskService.getAllTasksByUser(userId);
    }

    @PostMapping
    public ResponseEntity<UserTask> createTask(
            @PathVariable Long userId,
            @RequestBody UserTask userTask) {
        return ResponseEntity.ok(userTaskService.createTask(userId, userTask));
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<UserTask> updateTask(
            @PathVariable Long userId,
            @PathVariable Long taskId,
            @RequestBody UserTask userTask) {
        try {
            return ResponseEntity.ok(userTaskService.updateTask(taskId, userTask));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long userId,
            @PathVariable Long taskId) {
        userTaskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }
}