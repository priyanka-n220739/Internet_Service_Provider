package com.isp.model;

import java.sql.Timestamp;

public class Complaint {
    private int complaintId;
    private int userId;
    private String userName; // For display
    private String description;
    private String status;
    private Timestamp createdAt;

    public Complaint() {}

    public Complaint(int complaintId, int userId, String description, String status, Timestamp createdAt) {
        this.complaintId = complaintId;
        this.userId = userId;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
