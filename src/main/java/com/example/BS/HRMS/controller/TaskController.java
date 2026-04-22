package com.example.BS.HRMS.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BS.HRMS.dto.ApiResponse;
import com.example.BS.HRMS.dto.TaskAdminRequest;
import com.example.BS.HRMS.dto.TaskResponseDTO;
import com.example.BS.HRMS.dto.TaskUserUpdateRequest;
import com.example.BS.HRMS.entity.Task;
import com.example.BS.HRMS.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin("*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // 🔥 ADMIN - GET ALL TASKS
    @GetMapping("/admin")
    public ApiResponse<List<Task>> getAllTasks() {
        return new ApiResponse<>(true, "Tasks fetched successfully", taskService.getAllTasks());
    }

    // 🔥 ADMIN - CREATE TASK
    @PostMapping("/admin")
    public ApiResponse<Task> createTask(@Valid @RequestBody TaskAdminRequest request) {
        return new ApiResponse<>(true, "Task created successfully", taskService.createTask(request));
    }

    // 🔥 ADMIN - UPDATE TASK
    @PutMapping("/admin/{taskId}")
    public ApiResponse<Task> updateTaskByAdmin(@PathVariable Long taskId,
                                               @Valid @RequestBody TaskAdminRequest request) {
        return new ApiResponse<>(true, "Task updated successfully",
                taskService.updateTaskByAdmin(taskId, request));
    }

    // 🔥 ADMIN - DELETE TASK
    @DeleteMapping("/admin/{taskId}")
    public ApiResponse<Void> deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return new ApiResponse<>(true, "Task deleted successfully", null);
    }

    // 🔥 USER - GET TASKS BY EMPLOYEE ID
    @GetMapping("/user/{empId}")
    public ApiResponse<List<TaskResponseDTO>> getTasksByEmpId(@PathVariable String empId) {
        List<TaskResponseDTO> tasks = taskService.getTasksByEmpId(empId);
        return new ApiResponse<>(true, "User tasks fetched successfully", tasks);
    }

    // 🔥 USER - UPDATE TASK STATUS
    @PutMapping("/user/{taskId}")
    public ApiResponse<Task> updateTaskByUser(@PathVariable Long taskId,
                                              @Valid @RequestBody TaskUserUpdateRequest request) {
        return new ApiResponse<>(true, "Task updated by user successfully",
                taskService.updateTaskByUser(taskId, request));
    }
}