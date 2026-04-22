package com.example.BS.HRMS.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.BS.HRMS.entity.AdminRequest;
import com.example.BS.HRMS.repository.AdminRequestRepository;

@RestController
@RequestMapping("/api/admin-requests")
@CrossOrigin(origins = "*")
public class AdminRequestController {

    @Autowired
    private AdminRequestRepository repo;

    @GetMapping
    public List<AdminRequest> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody AdminRequest request) {
        request.setStatus("PENDING");
        AdminRequest saved = repo.save(request);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approve(@PathVariable Long id) {
        return repo.findById(id).map(r -> {
            r.setStatus("APPROVED");
            repo.save(r);
            return ResponseEntity.ok("Approved");
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<?> reject(@PathVariable Long id) {
        return repo.findById(id).map(r -> {
            r.setStatus("REJECTED");
            repo.save(r);
            return ResponseEntity.ok("Rejected");
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status")
    public ResponseEntity<?> getStatus(@RequestParam String email) {
        List<AdminRequest> results = repo.findAllByEmail(email);

        if (results.isEmpty()) {
            return ResponseEntity.ok(Map.of("status", "PENDING"));
        }

        AdminRequest latest = results.get(results.size() - 1);
        return ResponseEntity.ok(Map.of("status", latest.getStatus()));
    }
}