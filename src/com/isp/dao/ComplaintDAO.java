package com.isp.dao;

import com.isp.model.Complaint;
import com.isp.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAO {
    public void registerComplaint(Complaint complaint) throws SQLException {
        String sql = "INSERT INTO complaints (user_id, description, status) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, complaint.getUserId());
            stmt.setString(2, complaint.getDescription());
            stmt.setString(3, complaint.getStatus());
            stmt.executeUpdate();
        }
    }

    public List<Complaint> getAllComplaints() throws SQLException {
        List<Complaint> complaints = new ArrayList<>();
        String sql = "SELECT c.*, u.name as user_name FROM complaints c JOIN users u ON c.user_id = u.id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Complaint complaint = new Complaint(rs.getInt("complaint_id"), rs.getInt("user_id"), 
                                                    rs.getString("description"), rs.getString("status"), 
                                                    rs.getTimestamp("created_at"));
                complaint.setUserName(rs.getString("user_name"));
                complaint.setUserName(rs.getString("user_name"));
                complaints.add(complaint);
            }
        }
        return complaints;
    }

    public void updateComplaintStatus(int complaintId, String status) throws SQLException {
        String sql = "UPDATE complaints SET status = ? WHERE complaint_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, complaintId);
            stmt.executeUpdate();
        }
    }
}
