// package com.example.BS.HRMS.service;

// import com.example.BS.HRMS.dto.TaskAdminRequest;
// import com.example.BS.HRMS.dto.TaskResponseDTO;
// import com.example.BS.HRMS.dto.TaskUserUpdateRequest;
// import com.example.BS.HRMS.entity.Task;
// import com.example.BS.HRMS.repository.TaskRepository;
// import org.springframework.stereotype.Service;

// import java.util.List;
// import java.util.stream.Collectors;

// @Service
// public class TaskService {

//     private final TaskRepository taskRepo;

//     public TaskService(TaskRepository taskRepo) {
//         this.taskRepo = taskRepo;
//     }

//     // 🔥 CREATE TASK (ADMIN)
//     public Task createTask(TaskAdminRequest request) {
//         Task task = new Task();

//         task.setTitle(request.getTitle());
//         task.setDescription(request.getDescription());
//         task.setAssignee(request.getAssignee()); // ✅ employee name
//         task.setEmpId(request.getEmpId());       // ✅ employee ID
//         task.setDue(request.getDue());
//         task.setPriority(request.getPriority());

//         task.setStatus("todo");
//         task.setProgress(0);

//         return taskRepo.save(task);
//     }

//     // 🔥 GET ALL TASKS (ADMIN)
//     public List<Task> getAllTasks() {
//         return taskRepo.findAll();
//     }

//     // 🔥 GET TASKS BY EMPLOYEE ID (USER SIDE)
//     // ✅ Return safe DTO, hide sensitive fields
//     public List<TaskResponseDTO> getTasksByEmpId(String empId) {
//         List<Task> tasks = taskRepo.findByEmpId(empId);
//         return tasks.stream()
//                 .map(task -> new TaskResponseDTO(
//                         task.getId(),
//                         task.getTitle(),
//                         task.getDescription(),
//                         task.getStatus()
//                 ))
//                 .collect(Collectors.toList());
//     }

//     // 🔥 UPDATE TASK (ADMIN)
//     public Task updateTaskByAdmin(Long id, TaskAdminRequest request) {
//         Task task = taskRepo.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Task not found"));

//         task.setTitle(request.getTitle());
//         task.setDescription(request.getDescription());
//         task.setAssignee(request.getAssignee());
//         task.setEmpId(request.getEmpId());
//         task.setDue(request.getDue());
//         task.setPriority(request.getPriority());

//         return taskRepo.save(task);
//     }

//     // 🔥 USER UPDATE STATUS
//     public Task updateTaskByUser(Long id, TaskUserUpdateRequest request) {
//         Task task = taskRepo.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Task not found"));

//         task.setStatus(request.getStatus());
//         task.setProgress(request.getProgress());

//         return taskRepo.save(task);
//     }

//     // 🔥 DELETE TASK
//     public void deleteTask(Long id) {
//         taskRepo.deleteById(id);
//     }
// }
package com.example.BS.HRMS.service;

import com.example.BS.HRMS.dto.TaskAdminRequest;
import com.example.BS.HRMS.dto.TaskResponseDTO;
import com.example.BS.HRMS.dto.TaskUserUpdateRequest;
import com.example.BS.HRMS.entity.Task;
import com.example.BS.HRMS.entity.User;
import com.example.BS.HRMS.repository.TaskRepository;
import com.example.BS.HRMS.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepo;
    private final UserRepository userRepo;   // ✅ User table lookup

    public TaskService(TaskRepository taskRepo, UserRepository userRepo) {
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
    }

    // ── ADMIN: Create Task ────────────────────────────────────────
    // Admin sirf name type chestadu — empId automatic ga vasthundi
    public Task createTask(TaskAdminRequest request) {

        // ✅ assignee name tho User table lo empId find cheyyi
        String empId = findEmpIdByName(request.getAssignee());

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setAssignee(request.getAssignee()); // name store cheyyi
        task.setEmpId(empId);                    // auto-set empId
        task.setDue(request.getDue());
        task.setPriority(request.getPriority());
        task.setStatus("todo");
        task.setProgress(0);

        return taskRepo.save(task);
    }

    // ── ADMIN: Get All Tasks ──────────────────────────────────────
    public List<Task> getAllTasks() {
        return taskRepo.findAll();
    }

    // ── USER: Get Tasks by empId ──────────────────────────────────
    // HomeScreen lo empId tho call chestundi
    public List<TaskResponseDTO> getTasksByEmpId(String empId) {
        List<Task> tasks = taskRepo.findByEmpId(empId);
        return tasks.stream()
                .map(task -> new TaskResponseDTO(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus()
                ))
                .collect(Collectors.toList());
    }

    // ── ADMIN: Update Task ────────────────────────────────────────
    public Task updateTaskByAdmin(Long id, TaskAdminRequest request) {
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found: " + id));

        // assignee name change chesthe empId also update cheyyi
        String empId = findEmpIdByName(request.getAssignee());

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setAssignee(request.getAssignee());
        task.setEmpId(empId);
        task.setDue(request.getDue());
        task.setPriority(request.getPriority());

        return taskRepo.save(task);
    }

    // ── USER: Update Status + Progress ───────────────────────────
    public Task updateTaskByUser(Long id, TaskUserUpdateRequest request) {
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found: " + id));

        task.setStatus(request.getStatus());
        task.setProgress(request.getProgress());

        return taskRepo.save(task);
    }

    // ── ADMIN: Delete Task ────────────────────────────────────────
    public void deleteTask(Long id) {
        taskRepo.deleteById(id);
    }

    // ── Helper: assignee name → empId lookup ─────────────────────
    // User.name tho match chesi empId return chestundi
    // Name found kaakapothe clear error message
    private String findEmpIdByName(String assigneeName) {
        if (assigneeName == null || assigneeName.isBlank()) {
            throw new RuntimeException("Assignee name is required");
        }

        // Case-insensitive name search
        return userRepo.findAll().stream()
                .filter(u -> u.getName().equalsIgnoreCase(assigneeName.trim()))
                .map(User::getEmpId)
                .findFirst()
                .orElseThrow(() -> new RuntimeException(
                        "Employee not found with name: '" + assigneeName +
                        "'. Please check the name and try again."
                ));
    }
}