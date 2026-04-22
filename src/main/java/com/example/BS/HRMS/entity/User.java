// package com.example.BS.HRMS.entity;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.Transient;
// import jakarta.validation.constraints.Email;
// import jakarta.validation.constraints.NotBlank;
// import jakarta.validation.constraints.Pattern;
// import jakarta.validation.constraints.Size;

// @Entity
// public class User {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

    
//     @NotBlank(message = "Name is required")
//     @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only letters")
//     private String name;

//     @NotBlank(message = "Email is required")
//     @Email(message = "Email must be valid")
//     private String email;

//     @NotBlank(message = "Employee ID is required")
//     @Pattern(regexp = "^[A-Za-z0-9]+$", message = "Employee ID can contain letters and numbers")
//     private String empId;

//     @NotBlank(message = "Designation is required")
//     @Pattern(regexp = "^[A-Za-z0-9 ]+$", message = "Designation can contain letters and numbers")
//     private String designation;

//     @NotBlank(message = "Password is required")
//     @Size(min = 6, message = "Password must be at least 6 characters")
//     private String password;

//     @Transient
//     @NotBlank(message = "Confirm password is required")
//     private String confirmPassword;

//     // Getters & Setters
//     public Long getId() { return id; }

//     public String getName() { return name; }
//     public void setName(String name) { this.name = name; }

//     public String getEmail() { return email; }
//     public void setEmail(String email) { this.email = email; }

//     public String getEmpId() { return empId; }
//     public void setEmpId(String empId) { this.empId = empId; }

//     public String getDesignation() { return designation; }
//     public void setDesignation(String designation) { this.designation = designation; }

//     public String getPassword() { return password; }
//     public void setPassword(String password) { this.password = password; }

//     public String getConfirmPassword() { return confirmPassword; }
//     public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
// }
package com.example.BS.HRMS.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only letters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Employee ID is required")
    @Pattern(regexp = "^[A-Za-z0-9]+$", message = "Employee ID can contain letters and numbers")
    private String empId;

    @NotBlank(message = "Designation is required")
    @Pattern(regexp = "^[A-Za-z0-9 ]+$", message = "Designation can contain letters and numbers")
    private String designation;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @Transient
    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;

    // ── One User → Many Leaves ──────────────────────────────
    // @JsonIgnore: login response లో leaves list రాకుండా చేస్తుంది
    @JsonIgnore
    @OneToMany(
        mappedBy      = "user",        // Leave entity లో "user" field
        cascade       = CascadeType.ALL,
        fetch         = FetchType.LAZY,
        orphanRemoval = true
    )
    private List<Leave> leaves;

    // ── Getters & Setters ───────────────────────────────────

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }

    public List<Leave> getLeaves() { return leaves; }
    public void setLeaves(List<Leave> leaves) { this.leaves = leaves; }
}