package com.isp.ui;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    public MainDashboard() {
        setTitle("ISP Automation System - Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));

        tabbedPane.addTab("Dashboard", new DashboardPanel());
        tabbedPane.addTab("User Management", new UserPanel());
        tabbedPane.addTab("Plan Management", new PlanPanel());
        tabbedPane.addTab("Billing System", new BillingPanel());
        tabbedPane.addTab("Complaint Management", new ComplaintPanel());

        add(tabbedPane);
        
        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("System");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            this.dispose();
        });
        menu.add(logoutItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);
    }
}
