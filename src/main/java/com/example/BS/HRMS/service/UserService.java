// package com.example.BS.HRMS.service;

// import org.springframework.stereotype.Service;

// import com.example.BS.HRMS.entity.User;
// import com.example.BS.HRMS.repository.UserRepository;

// @Service
// public class UserService {

//     private final UserRepository repo;

//     public UserService(UserRepository repo) {
//         this.repo = repo;
//     }

//     // ✅ REGISTER
//     public User register(User user) throws Exception {

//         if (!user.getPassword().equals(user.getConfirmPassword())) {
//             throw new Exception("Passwords do not match");
//         }

//         if (repo.existsByEmail(user.getEmail())) {
//             throw new Exception("Email already registered");
//         }

//         if (repo.findByEmpId(user.getEmpId()) != null) {
//             throw new Exception("Employee ID already exists");
//         }

//         return repo.save(user);
//     }

//     // ✅ LOGIN
//     public User login(String empId, String password) {

//         User user = repo.findByEmpId(empId);

//         if (user == null) {
//             throw new RuntimeException("Employee not found");
//         }

//         if (!user.getPassword().equals(password)) {
//             throw new RuntimeException("Invalid password");
//         }

//         return user;
//     }

//     // ✅ RESET PASSWORD (🔥 ADD THIS METHOD)
//     public void updatePassword(String email, String newPassword) {

//         User user = repo.findByEmail(email);

//         if (user == null) {
//             throw new RuntimeException("User not found with this email");
//         }

//         user.setPassword(newPassword);

//         // optional: confirmPassword update (if you are storing it)
//         user.setConfirmPassword(newPassword);

//         repo.save(user);
//     }
// }

package com.example.BS.HRMS.service;

import org.springframework.stereotype.Service;

import com.example.BS.HRMS.entity.User;
import com.example.BS.HRMS.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    // ✅ REGISTER
    public User register(User user) throws Exception {
        if (!user.getPassword().equals(user.getConfirmPassword())) {
            throw new Exception("Passwords do not match");
        }
        if (repo.existsByEmail(user.getEmail())) {
            throw new Exception("Email already registered");
        }
        if (repo.findByEmpId(user.getEmpId()) != null) {
            throw new Exception("Employee ID already exists");
        }
        return repo.save(user);
    }

    // ✅ LOGIN
    public User login(String empId, String password) {
        User user = repo.findByEmpId(empId);
        if (user == null) {
            throw new RuntimeException("Employee not found");
        }
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }
        return user;
    }

    // ✅ RESET PASSWORD
    public void updatePassword(String email, String newPassword) {
        User user = repo.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found with this email");
        }
        user.setPassword(newPassword);
        user.setConfirmPassword(newPassword);
        repo.save(user);
    }

    // ✅ TOTAL EMPLOYEES COUNT — Admin Dashboard కోసం
    public long getEmployeeCount() {
        return repo.count();
    }
}