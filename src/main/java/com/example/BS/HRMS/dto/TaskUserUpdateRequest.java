package com.example.BS.HRMS.dto;

public class TaskUserUpdateRequest {

    private String status;
    private double progress;

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getProgress() { return progress; }
    public void setProgress(double progress) { this.progress = progress; }
}