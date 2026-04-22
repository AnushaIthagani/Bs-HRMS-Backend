 
// package com.example.BS.HRMS.service;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.example.BS.HRMS.entity.Leave;
// import com.example.BS.HRMS.entity.User;
// import com.example.BS.HRMS.repository.LeaveRepository;
// import com.example.BS.HRMS.repository.UserRepository;

// @Service
// public class LeaveService {

//     @Autowired
//     private LeaveRepository leaveRepository;

//     @Autowired
//     private UserRepository userRepository;

//     public Leave applyLeave(Leave leave) {
//         // ✅ empId null check
//         if (leave.getEmpId() == null || leave.getEmpId().trim().isEmpty()) {
//             throw new RuntimeException("Employee ID is required");
//         }

//         User user = userRepository.findByEmpId(leave.getEmpId().trim());
//         if (user == null) {
//             throw new RuntimeException("Employee not found with ID: " + leave.getEmpId());
//         }

//         leave.setEmpId(leave.getEmpId().trim()); // ✅ spaces remove
//         leave.setStatus("PENDING");
//         return leaveRepository.save(leave);
//     }

//     public List<Leave> getLeavesByEmpId(String empId) {
//         return leaveRepository.findByEmpId(empId);
//     }

//     public List<Leave> getAllLeaves() {
//         return leaveRepository.findAll();
//     }

//     public List<Leave> getByStatus(String status) {
//         return leaveRepository.findByStatus(status);
//     }

//     public Leave approveLeave(Long id) {
//         Leave leave = leaveRepository.findById(id)
//             .orElseThrow(() -> new RuntimeException("Leave not found: " + id));
//         leave.setStatus("APPROVED");
//         return leaveRepository.save(leave);
//     }

//     public Leave rejectLeave(Long id) {
//         Leave leave = leaveRepository.findById(id)
//             .orElseThrow(() -> new RuntimeException("Leave not found: " + id));
//         leave.setStatus("REJECTED");
//         return leaveRepository.save(leave);
//     }
// } 
package com.example.BS.HRMS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BS.HRMS.entity.Leave;
import com.example.BS.HRMS.entity.User;
import com.example.BS.HRMS.repository.LeaveRepository;
import com.example.BS.HRMS.repository.UserRepository;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private UserRepository userRepository;

    public Leave applyLeave(Leave leave) {
        if (leave.getEmpId() == null || leave.getEmpId().trim().isEmpty()) {
            throw new RuntimeException("Employee ID is required");
        }

        User user = userRepository.findByEmpId(leave.getEmpId().trim());
        if (user == null) {
            throw new RuntimeException("Employee not found with ID: " + leave.getEmpId());
        }

        leave.setEmpId(leave.getEmpId().trim());
        leave.setStatus("PENDING");
        return leaveRepository.save(leave);
    }

    public List<Leave> getLeavesByEmpId(String empId) {
        return leaveRepository.findByEmpId(empId);
    }

    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    public List<Leave> getByStatus(String status) {
        return leaveRepository.findByStatus(status);
    }

    public Leave approveLeave(Long id) {
        Leave leave = leaveRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Leave not found: " + id));
        leave.setStatus("APPROVED");
        return leaveRepository.save(leave);
    }

    public Leave rejectLeave(Long id) {
        Leave leave = leaveRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Leave not found: " + id));
        leave.setStatus("REJECTED");
        return leaveRepository.save(leave);
    }
}
