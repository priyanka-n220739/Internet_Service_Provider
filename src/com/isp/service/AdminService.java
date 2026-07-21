package com.isp.service;

import com.isp.dao.AdminDAO;
import com.isp.model.Admin;
import java.sql.SQLException;

public class AdminService {
    private AdminDAO adminDAO = new AdminDAO();

    public Admin authenticate(String username, String password) throws SQLException {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Username and Password are required.");
        }
        return adminDAO.login(username, password);
    }
}
