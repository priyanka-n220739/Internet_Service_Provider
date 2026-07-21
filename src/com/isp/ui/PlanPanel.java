package com.isp.ui;

import com.isp.model.Plan;
import com.isp.service.PlanService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class PlanPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField nameField, speedField, priceField;
    private PlanService planService = new PlanService();

    public PlanPanel() {
        setLayout(new BorderLayout());

        // Table
        model = new DefaultTableModel(new String[]{"ID", "Name", "Speed", "Price"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add / Update Plan"));
        
        formPanel.add(new JLabel("Plan Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Speed:"));
        speedField = new JTextField();
        formPanel.add(speedField);

        formPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        formPanel.add(priceField);

        JButton addBtn = new JButton("Add Plan");
        addBtn.addActionListener(e -> addPlan());
        formPanel.add(addBtn);

        JButton updateBtn = new JButton("Update Plan");
        updateBtn.addActionListener(e -> updatePlan());
        formPanel.add(updateBtn);

        JButton deleteBtn = new JButton("Delete Plan");
        deleteBtn.addActionListener(e -> deletePlan());
        formPanel.add(deleteBtn);

        add(formPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void refreshTable() {
        try {
            model.setRowCount(0);
            List<Plan> plans = planService.getAllPlans();
            for (Plan p : plans) {
                model.addRow(new Object[]{p.getId(), p.getName(), p.getSpeed(), p.getPrice()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void addPlan() {
        try {
            Plan p = new Plan(0, nameField.getText(), speedField.getText(), Double.parseDouble(priceField.getText()));
            planService.addPlan(p);
            refreshTable();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void updatePlan() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        try {
            int id = (int) model.getValueAt(row, 0);
            Plan p = new Plan(id, nameField.getText(), speedField.getText(), Double.parseDouble(priceField.getText()));
            planService.updatePlan(p);
            refreshTable();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void deletePlan() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        try {
            int id = (int) model.getValueAt(row, 0);
            planService.deletePlan(id);
            refreshTable();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        nameField.setText("");
        speedField.setText("");
        priceField.setText("");
    }
}
