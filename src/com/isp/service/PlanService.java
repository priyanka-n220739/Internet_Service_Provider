package com.isp.service;

import com.isp.dao.PlanDAO;
import com.isp.model.Plan;
import java.sql.SQLException;
import java.util.List;

public class PlanService {
    private PlanDAO planDAO = new PlanDAO();

    public void addPlan(Plan plan) throws SQLException {
        if (plan.getName().isEmpty() || plan.getPrice() <= 0) {
            throw new IllegalArgumentException("Invalid plan details.");
        }
        planDAO.addPlan(plan);
    }

    public List<Plan> getAllPlans() throws SQLException {
        return planDAO.getAllPlans();
    }

    public void updatePlan(Plan plan) throws SQLException {
        planDAO.updatePlan(plan);
    }

    public void deletePlan(int id) throws SQLException {
        planDAO.deletePlan(id);
    }
}
