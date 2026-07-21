package com.isp.ui;

import com.isp.model.Plan;
import com.isp.model.User;
import com.isp.service.PlanService;
import com.isp.service.UserService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class UserPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField nameField, phoneField, emailField, addressField;
    private JComboBox<Plan> planCombo;
    private UserService userService = new UserService();
    private PlanService planService = new PlanService();

    public UserPanel() {
        setLayout(new BorderLayout());

        // Table
        model = new DefaultTableModel(new String[]{"ID", "Name", "Phone", "Email", "Address", "Plan"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("User Form"));

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Address:"));
        addressField = new JTextField();
        formPanel.add(addressField);

        formPanel.add(new JLabel("Plan:"));
        planCombo = new JComboBox<>();
        loadPlans();
        formPanel.add(planCombo);

        JButton addBtn = new JButton("Add User");
        addBtn.addActionListener(e -> addUser());
        formPanel.add(addBtn);

        JButton updateBtn = new JButton("Update User");
        updateBtn.addActionListener(e -> updateUser());
        formPanel.add(updateBtn);

        JButton deleteBtn = new JButton("Delete User");
        deleteBtn.addActionListener(e -> deleteUser());
        formPanel.add(deleteBtn);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshAll());
        formPanel.add(refreshBtn);

        add(formPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void loadPlans() {
        try {
            planCombo.removeAllItems();
            List<Plan> plans = planService.getAllPlans();
            for (Plan p : plans) planCombo.addItem(p);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void refreshTable() {
        try {
            model.setRowCount(0);
            List<User> users = userService.getAllUsers();
            for (User u : users) {
                model.addRow(new Object[]{u.getId(), u.getName(), u.getPhone(), u.getEmail(), u.getAddress(), u.getPlanName()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void refreshAll() {
        refreshTable();
        loadPlans();
    }

    private void addUser() {
        try {
            Plan selectedPlan = (Plan) planCombo.getSelectedItem();
            User u = new User(0, nameField.getText(), phoneField.getText(), emailField.getText(), addressField.getText(), selectedPlan.getId());
            userService.addUser(u);
            refreshTable();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void updateUser() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        try {
            int id = (int) model.getValueAt(row, 0);
            Plan selectedPlan = (Plan) planCombo.getSelectedItem();
            User u = new User(id, nameField.getText(), phoneField.getText(), emailField.getText(), addressField.getText(), selectedPlan.getId());
            userService.updateUser(u);
            refreshTable();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deleteUser() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        try {
            int id = (int) model.getValueAt(row, 0);
            userService.deleteUser(id);
            refreshTable();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
    }
}
