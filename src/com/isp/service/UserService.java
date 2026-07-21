package com.isp.service;

import com.isp.dao.UserDAO;
import com.isp.model.User;
import java.sql.SQLException;
import java.util.List;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    public void addUser(User user) throws SQLException {
        if (user.getName().isEmpty() || user.getPhone().isEmpty()) {
            throw new IllegalArgumentException("Name and Phone are required.");
        }
        userDAO.addUser(user);
    }

    public List<User> getAllUsers() throws SQLException {
        return userDAO.getAllUsers();
    }

    public void updateUser(User user) throws SQLException {
        userDAO.updateUser(user);
    }

    public void deleteUser(int id) throws SQLException {
        userDAO.deleteUser(id);
    }

    public int getUserCount() throws SQLException {
        return userDAO.getUserCount();
    }
}
