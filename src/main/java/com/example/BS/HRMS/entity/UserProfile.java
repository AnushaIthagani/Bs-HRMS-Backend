package com.example.BS.HRMS.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "user_profiles")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emp_id", unique = true)
    private String empId;

    private String firstName;
    private String lastName;
    private String dob;
    private String designation;
    private String country;

    @Column(name = "state_val")
    @JsonProperty("state") // ✅ frontend కి "state" గా వస్తుంది
    private String stateVal;

    private String city;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(columnDefinition = "LONGTEXT")
    private String profilePhoto;

    public Long getId() { return id; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getStateVal() { return stateVal; }
    public void setStateVal(String stateVal) { this.stateVal = stateVal; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getProfilePhoto() { return profilePhoto; }
    public void setProfilePhoto(String profilePhoto) { this.profilePhoto = profilePhoto; }
}