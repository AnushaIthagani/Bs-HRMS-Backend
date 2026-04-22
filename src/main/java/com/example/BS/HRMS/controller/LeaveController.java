// package com.example.BS.HRMS.controller;

// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.CrossOrigin;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.BS.HRMS.entity.Leave;
// import com.example.BS.HRMS.service.LeaveService;

// @RestController
// @RequestMapping("/api/leaves")
// @CrossOrigin("*")
// public class LeaveController {

//     @Autowired
//     private LeaveService service;

//     @PostMapping("/apply")
//     public ResponseEntity<?> applyLeave(@RequestBody Leave leave) {
//         try {
//             Leave saved = service.applyLeave(leave);
//             return ResponseEntity.ok(saved);
//         } catch (Exception e) {
//             Map<String, String> error = new HashMap<>();
//             error.put("message", e.getMessage());
//             return ResponseEntity.badRequest().body(error);
//         }
//     }

//     @GetMapping("/user/{empId}")
//     public ResponseEntity<?> getUserLeaves(@PathVariable String empId) {
//         try {
//             List<Leave> leaves = service.getLeavesByEmpId(empId);
//             return ResponseEntity.ok(leaves);
//         } catch (Exception e) {
//             Map<String, String> error = new HashMap<>();
//             error.put("message", e.getMessage());
//             return ResponseEntity.badRequest().body(error);
//         }
//     }

//     @GetMapping("/all")
//     public List<Leave> getAll() {
//         return service.getAllLeaves();
//     }

//     @GetMapping("/status/{status}")
//     public List<Leave> getByStatus(@PathVariable String status) {
//         return service.getByStatus(status);
//     }

//     // ✅ NEW — Dashboard stats కోసం
//     @GetMapping("/stats")
//     public ResponseEntity<Map<String, Long>> getStats() {
//         Map<String, Long> stats = new HashMap<>();
//         stats.put("approved", (long) service.getByStatus("APPROVED").size());
//         stats.put("pending",  (long) service.getByStatus("PENDING").size());
//         stats.put("rejected", (long) service.getByStatus("REJECTED").size());
//         return ResponseEntity.ok(stats);
//     }

//     @PutMapping("/{id}/approve")
//     public ResponseEntity<?> approve(@PathVariable Long id) {
//         try {
//             Leave leave = service.approveLeave(id);
//             return ResponseEntity.ok(leave);
//         } catch (Exception e) {
//             Map<String, String> error = new HashMap<>();
//             error.put("message", e.getMessage());
//             return ResponseEntity.badRequest().body(error);
//         }
//     }

//     @PutMapping("/{id}/reject")
//     public ResponseEntity<?> reject(@PathVariable Long id) {
//         try {
//             Leave leave = service.rejectLeave(id);
//             return ResponseEntity.ok(leave);
//         } catch (Exception e) {
//             Map<String, String> error = new HashMap<>();
//             error.put("message", e.getMessage());
//             return ResponseEntity.badRequest().body(error);
//         }
//     }
// }
package com.example.BS.HRMS.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BS.HRMS.entity.Leave;
import com.example.BS.HRMS.service.LeaveService;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin("*")
public class LeaveController {

    @Autowired
    private LeaveService service;

    @PostMapping("/apply")
    public ResponseEntity<?> applyLeave(@RequestBody Leave leave) {
        try {
            Leave saved = service.applyLeave(leave);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/user/{empId}")
    public ResponseEntity<?> getUserLeaves(@PathVariable String empId) {
        try {
            List<Leave> leaves = service.getLeavesByEmpId(empId);
            return ResponseEntity.ok(leaves);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/all")
    public List<Leave> getAll() {
        return service.getAllLeaves();
    }

    @GetMapping("/status/{status}")
    public List<Leave> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    // ✅ UPDATED — Today on leave count చూపిస్తుంది
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        String today = java.time.LocalDate.now().toString();

        long todayApproved = service.getByStatus("APPROVED")
            .stream()
            .filter(l -> l.getStartDate() != null && l.getEndDate() != null
                      && today.compareTo(l.getStartDate()) >= 0
                      && today.compareTo(l.getEndDate())   <= 0)
            .count();

        Map<String, Long> stats = new HashMap<>();
        stats.put("approved", todayApproved);
        stats.put("pending",  (long) service.getByStatus("PENDING").size());
        stats.put("rejected", (long) service.getByStatus("REJECTED").size());
        return ResponseEntity.ok(stats);
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approve(@PathVariable Long id) {
        try {
            Leave leave = service.approveLeave(id);
            return ResponseEntity.ok(leave);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<?> reject(@PathVariable Long id) {
        try {
            Leave leave = service.rejectLeave(id);
            return ResponseEntity.ok(leave);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}