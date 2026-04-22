// package com.example.BS.HRMS.entity;
 
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.Table;
 
// @Entity
// @Table(name = "leaves")
// public class Leave {
 
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;
 
//     private String empId;
//     private String employeeName;   // ✅ Employee name field added
//     private String leaveType;
//     private String startDate;
//     private String endDate;
//     private String reason;
//     private String status;         // PENDING, APPROVED, REJECTED
 
//     // ── Getters & Setters ──────────────────────────────────────
 
//     public Long getId() { return id; }
 
//     public String getEmpId() { return empId; }
//     public void setEmpId(String empId) { this.empId = empId; }
 
//     public String getEmployeeName() { return employeeName; }
//     public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
 
//     public String getLeaveType() { return leaveType; }
//     public void setLeaveType(String leaveType) { this.leaveType = leaveType; }
 
//     public String getStartDate() { return startDate; }
//     public void setStartDate(String startDate) { this.startDate = startDate; }
 
//     public String getEndDate() { return endDate; }
//     public void setEndDate(String endDate) { this.endDate = endDate; }
 
//     public String getReason() { return reason; }
//     public void setReason(String reason) { this.reason = reason; }
 
//     public String getStatus() { return status; }
//     public void setStatus(String status) { this.status = status; }
// }
package com.example.BS.HRMS.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "leaves")
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ DB లో "emp_id" column గా store అవుతుంది
    @Column(name = "emp_id")
    private String empId;

    private String leaveType;
    private String startDate;
    private String endDate;
    private String reason;
    private String status;

    // ✅ emp_id column reuse చేస్తాం — insertable/updatable false
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
        name = "emp_id",
        referencedColumnName = "empId",
        insertable = false,
        updatable = false
    )
    @JsonIgnoreProperties({"leaves","password","confirmPassword"})
    private User user;

    // ✅ employeeName — DB లో store కాదు, response లో మాత్రమే
    @Transient
    public String getEmployeeName() {
        return (user != null) ? user.getName() : "Unknown";
    }

    // Getters & Setters
    public Long getId() { return id; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}