package com.isp.service;

import com.isp.dao.ComplaintDAO;
import com.isp.model.Complaint;
import java.sql.SQLException;
import java.util.List;

public class ComplaintService {
    private ComplaintDAO complaintDAO = new ComplaintDAO();

    public void registerComplaint(Complaint complaint) throws SQLException {
        if (complaint.getDescription().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }
        complaintDAO.registerComplaint(complaint);
    }

    public List<Complaint> getAllComplaints() throws SQLException {
        return complaintDAO.getAllComplaints();
    }

    public void updateComplaintStatus(int complaintId, String status) throws SQLException {
        complaintDAO.updateComplaintStatus(complaintId, status);
    }
}
