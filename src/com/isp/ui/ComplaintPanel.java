package com.isp.ui;

import com.isp.model.Complaint;
import com.isp.model.User;
import com.isp.service.ComplaintService;
import com.isp.service.UserService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class ComplaintPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JComboBox<User> userCombo;
    private JTextArea descArea;
    private JComboBox<String> statusCombo;
    private ComplaintService complaintService = new ComplaintService();
    private UserService userService = new UserService();

    public ComplaintPanel() {
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"ID", "User", "Description", "Status", "Date"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Complaint Registration & Tracking"));

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.add(new JLabel("Customer:"));
        userCombo = new JComboBox<>();
        loadUsers();
        inputPanel.add(userCombo);

        inputPanel.add(new JLabel("Description:"));
        descArea = new JTextArea(3, 20);
        inputPanel.add(new JScrollPane(descArea));

        inputPanel.add(new JLabel("Current Status:"));
        statusCombo = new JComboBox<>(new String[]{"OPEN", "IN_PROGRESS", "RESOLVED"});
        inputPanel.add(statusCombo);

        formPanel.add(inputPanel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton regBtn = new JButton("Register Complaint");
        regBtn.addActionListener(e -> register());
        btnPanel.add(regBtn);

        JButton updateBtn = new JButton("Update Status");
        updateBtn.addActionListener(e -> updateStatus());
        btnPanel.add(updateBtn);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshAll());
        btnPanel.add(refreshBtn);

        formPanel.add(btnPanel, BorderLayout.SOUTH);
        add(formPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void loadUsers() {
        try {
            userCombo.removeAllItems();
            List<User> users = userService.getAllUsers();
            for (User u : users) userCombo.addItem(u);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void refreshTable() {
        try {
            model.setRowCount(0);
            List<Complaint> complaints = complaintService.getAllComplaints();
            for (Complaint c : complaints) {
                model.addRow(new Object[]{c.getComplaintId(), c.getUserName(), c.getDescription(), c.getStatus(), c.getCreatedAt()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void refreshAll() {
        refreshTable();
        loadUsers();
    }

    private void register() {
        try {
            User u = (User) userCombo.getSelectedItem();
            Complaint c = new Complaint(0, u.getId(), descArea.getText(), "OPEN", null);
            complaintService.registerComplaint(c);
            refreshTable();
            descArea.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void updateStatus() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        try {
            int id = (int) model.getValueAt(row, 0);
            String status = (String) statusCombo.getSelectedItem();
            complaintService.updateComplaintStatus(id, status);
            refreshTable();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
