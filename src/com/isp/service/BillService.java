package com.isp.service;

import com.isp.dao.BillDAO;
import com.isp.model.Bill;
import java.sql.SQLException;
import java.util.List;

public class BillService {
    private BillDAO billDAO = new BillDAO();

    public void generateBill(Bill bill) throws SQLException {
        billDAO.generateBill(bill);
    }

    public List<Bill> getAllBills() throws SQLException {
        return billDAO.getAllBills();
    }

    public void updatePaymentStatus(int billId, String status) throws SQLException {
        billDAO.updatePaymentStatus(billId, status);
    }

    public double getTotalRevenue() throws SQLException {
        return billDAO.getTotalRevenue();
    }
}
