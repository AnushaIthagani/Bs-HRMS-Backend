package com.example.BS.HRMS.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "admin_requests")
public class AdminRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;    
    private String email;
    private String empId;   
    private String status; 

    public AdminRequest() {} // ✅ important

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}