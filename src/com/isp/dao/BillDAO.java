package com.isp.dao;

import com.isp.model.Bill;
import com.isp.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {
    public void generateBill(Bill bill) throws SQLException {
        String sql = "INSERT INTO bills (user_id, month, amount, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bill.getUserId());
            stmt.setString(2, bill.getMonth());
            stmt.setDouble(3, bill.getAmount());
            stmt.setString(4, bill.getStatus());
            stmt.executeUpdate();
        }
    }

    public List<Bill> getAllBills() throws SQLException {
        List<Bill> bills = new ArrayList<>();
        String sql = "SELECT b.*, u.name as user_name FROM bills b JOIN users u ON b.user_id = u.id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Bill bill = new Bill(rs.getInt("bill_id"), rs.getInt("user_id"), rs.getString("month"), 
                                     rs.getDouble("amount"), rs.getString("status"), rs.getTimestamp("generation_date"));
                bill.setUserName(rs.getString("user_name"));
                bills.add(bill);
            }
        }
        return bills;
    }

    public void updatePaymentStatus(int billId, String status) throws SQLException {
        String sql = "UPDATE bills SET status = ? WHERE bill_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, billId);
            stmt.executeUpdate();
        }
    }

    public double getTotalRevenue() throws SQLException {
        String sql = "SELECT SUM(amount) FROM bills WHERE status = 'PAID'";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        }
        return 0.0;
    }
}
