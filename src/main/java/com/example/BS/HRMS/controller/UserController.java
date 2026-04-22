// package com.example.BS.HRMS.controller;

// import java.util.HashMap;
// import java.util.Map;

// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.CrossOrigin;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.BS.HRMS.entity.User;
// import com.example.BS.HRMS.service.UserService;

// import jakarta.validation.Valid;

// @RestController
// @RequestMapping("/api/users")
// @CrossOrigin(origins = "*")
// public class UserController {

//     private final UserService service;

//     public UserController(UserService service) {
//         this.service = service;
//     }

//     // ✅ REGISTER API
//     @PostMapping("/register")
//     public ResponseEntity<?> register(@Valid @RequestBody User user) {
//         try {
//             User saved = service.register(user);
//             return ResponseEntity.ok(saved);
//         } catch (Exception e) {

//             Map<String, String> error = new HashMap<>();
//             error.put("message", e.getMessage());

//             return ResponseEntity.badRequest().body(error);
//         }
//     }

//     // ✅ LOGIN API
//     @PostMapping("/login")
//     public ResponseEntity<?> login(@RequestBody User user) {
//         try {
//             String empId = user.getEmpId();
//             String password = user.getPassword();

//             // 🔐 ADMIN HARDCODE
//             if ("admin".equalsIgnoreCase(empId) && "admin123".equals(password)) {
//                 User admin = new User();
//                 admin.setEmpId("admin");
//                 admin.setName("Administrator");
                
//                 return ResponseEntity.ok(admin);
//             }

//             // 👤 NORMAL USER LOGIN
//             User loggedUser = service.login(empId, password);
//             return ResponseEntity.ok(loggedUser);

//         } catch (Exception e) {

//             Map<String, String> error = new HashMap<>();
//             error.put("message", e.getMessage());

//             return ResponseEntity.badRequest().body(error);
//         }
//     }
// }
package com.example.BS.HRMS.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BS.HRMS.entity.User;
import com.example.BS.HRMS.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // ✅ REGISTER API
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody User user) {
        try {
            User saved = service.register(user);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    // ✅ LOGIN API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        try {
            String empId    = user.getEmpId();
            String password = user.getPassword();

            if ("admin".equalsIgnoreCase(empId) && "admin123".equals(password)) {
                User admin = new User();
                admin.setEmpId("admin");
                admin.setName("Administrator");
                return ResponseEntity.ok(admin);
            }

            User loggedUser = service.login(empId, password);
            return ResponseEntity.ok(loggedUser);

        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    // ✅ TOTAL EMPLOYEES COUNT API — Admin Dashboard కోసం
    @GetMapping("/count")
    public ResponseEntity<?> getEmployeeCount() {
        try {
            Map<String, Long> result = new HashMap<>();
            result.put("totalEmployees", service.getEmployeeCount());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}