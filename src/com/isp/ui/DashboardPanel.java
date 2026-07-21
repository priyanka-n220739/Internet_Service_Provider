package com.isp.ui;

import com.isp.service.BillService;
import com.isp.service.UserService;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class DashboardPanel extends JPanel {
    private JLabel totalUsersLabel;
    private JLabel totalRevenueLabel;
    private UserService userService = new UserService();
    private BillService billService = new BillService();

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(236, 240, 241));

        JLabel title = new JLabel("System Overview", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        statsPanel.setBackground(new Color(236, 240, 241));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        totalUsersLabel = createStatCard("Total Users", "0", new Color(52, 152, 219));
        totalRevenueLabel = createStatCard("Total Revenue", "₹0.0", new Color(46, 204, 113));

        statsPanel.add(totalUsersLabel);
        statsPanel.add(totalRevenueLabel);

        add(statsPanel, BorderLayout.CENTER);

        JButton refreshBtn = new JButton("Refresh Data");
        refreshBtn.addActionListener(e -> refreshData());
        JPanel btnPanel = new JPanel();
        btnPanel.add(refreshBtn);
        add(btnPanel, BorderLayout.SOUTH);

        refreshData();
    }

    private JLabel createStatCard(String title, String value, Color color) {
        JLabel label = new JLabel("<html><center><font size='6'>" + title + "</font><br><font size='7'><b>" + value + "</b></font></center></html>");
        label.setOpaque(true);
        label.setBackground(color);
        label.setForeground(Color.WHITE);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        return label;
    }

    private void refreshData() {
        try {
            int users = userService.getUserCount();
            double revenue = billService.getTotalRevenue();
            totalUsersLabel.setText("<html><center><font size='6'>Total Users</font><br><font size='7'><b>" + users + "</b></font></center></html>");
            totalRevenueLabel.setText("<html><center><font size='6'>Total Revenue</font><br><font size='7'><b>₹" + revenue + "</b></font></center></html>");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching statistics: " + e.getMessage());
        }
    }
}
