package com.isp.dao;

import com.isp.model.Plan;
import com.isp.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlanDAO {
    public void addPlan(Plan plan) throws SQLException {
        String sql = "INSERT INTO plans (name, speed, price) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, plan.getName());
            stmt.setString(2, plan.getSpeed());
            stmt.setDouble(3, plan.getPrice());
            stmt.executeUpdate();
        }
    }

    public List<Plan> getAllPlans() throws SQLException {
        List<Plan> plans = new ArrayList<>();
        String sql = "SELECT * FROM plans";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                plans.add(new Plan(rs.getInt("id"), rs.getString("name"), rs.getString("speed"), rs.getDouble("price")));
            }
        }
        return plans;
    }

    public void updatePlan(Plan plan) throws SQLException {
        String sql = "UPDATE plans SET name = ?, speed = ?, price = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, plan.getName());
            stmt.setString(2, plan.getSpeed());
            stmt.setDouble(3, plan.getPrice());
            stmt.setInt(4, plan.getId());
            stmt.executeUpdate();
        }
    }

    public void deletePlan(int id) throws SQLException {
        String sql = "DELETE FROM plans WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
