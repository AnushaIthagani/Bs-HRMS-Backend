package com.example.BS.HRMS.dto;

public class TaskAdminRequest {

    private String title;
    private String description;
    private String assignee; // ✅ name
    private String empId;    // ✅ employee id
    private String due;
    private String priority;

    // GETTERS & SETTERS

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getDue() { return due; }
    public void setDue(String due) { this.due = due; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
}