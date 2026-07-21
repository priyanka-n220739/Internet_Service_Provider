package com.isp.ui;

import com.isp.model.Bill;
import com.isp.model.User;
import com.isp.service.BillService;
import com.isp.service.UserService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class BillingPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JComboBox<User> userCombo;
    private JTextField monthField, amountField;
    private JComboBox<String> statusCombo;
    private BillService billService = new BillService();
    private UserService userService = new UserService();

    public BillingPanel() {
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"Bill ID", "User", "Month", "Amount", "Status", "Date"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Billing Form"));

        formPanel.add(new JLabel("Customer:"));
        userCombo = new JComboBox<>();
        loadUsers();
        formPanel.add(userCombo);

        formPanel.add(new JLabel("Month:"));
        monthField = new JTextField();
        formPanel.add(monthField);

        formPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        formPanel.add(amountField);

        formPanel.add(new JLabel("Status:"));
        statusCombo = new JComboBox<>(new String[]{"UNPAID", "PAID"});
        formPanel.add(statusCombo);

        JButton generateBtn = new JButton("Generate Bill");
        generateBtn.addActionListener(e -> generateBill());
        formPanel.add(generateBtn);

        JButton markPaidBtn = new JButton("Mark as Paid");
        markPaidBtn.addActionListener(e -> updateStatus("PAID"));
        formPanel.add(markPaidBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshAll());
        formPanel.add(refreshBtn);

        add(formPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void loadUsers() {
        try {
            userCombo.removeAllItems();
            List<User> users = userService.getAllUsers();
            for (User u : users) {
                userCombo.addItem(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void refreshTable() {
        try {
            model.setRowCount(0);
            List<Bill> bills = billService.getAllBills();
            for (Bill b : bills) {
                model.addRow(new Object[]{b.getBillId(), b.getUserName(), b.getMonth(), b.getAmount(), b.getStatus(), b.getGenerationDate()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void refreshAll() {
        refreshTable();
        loadUsers();
    }

    private void generateBill() {
        try {
            User selectedUser = (User) userCombo.getSelectedItem();
            Bill b = new Bill(0, selectedUser.getId(), monthField.getText(), Double.parseDouble(amountField.getText()), (String) statusCombo.getSelectedItem(), null);
            billService.generateBill(b);
            refreshTable();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void updateStatus(String status) {
        int row = table.getSelectedRow();
        if (row == -1) return;
        try {
            int billId = (int) model.getValueAt(row, 0);
            billService.updatePaymentStatus(billId, status);
            refreshTable();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
