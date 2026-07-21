package com.isp.model;

import java.sql.Timestamp;

public class Bill {
    private int billId;
    private int userId;
    private String userName; // For display
    private String month;
    private double amount;
    private String status;
    private Timestamp generationDate;

    public Bill() {}

    public Bill(int billId, int userId, String month, double amount, String status, Timestamp generationDate) {
        this.billId = billId;
        this.userId = userId;
        this.month = month;
        this.amount = amount;
        this.status = status;
        this.generationDate = generationDate;
    }

    // Getters and Setters
    public int getBillId() { return billId; }
    public void setBillId(int billId) { this.billId = billId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Timestamp getGenerationDate() { return generationDate; }
    public void setGenerationDate(Timestamp generationDate) { this.generationDate = generationDate; }
}
