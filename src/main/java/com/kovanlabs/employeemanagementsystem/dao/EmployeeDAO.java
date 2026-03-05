package com.kovanlabs.employeemanagementsystem.dao;

import com.kovanlabs.employeemanagementsystem.model.EmployeeModel;

import java.util.List;

public interface EmployeeDAO {
    String addEmployeeDAO(EmployeeModel employeeModel);
    List<EmployeeModel> viewEmployeeDAO();
    String updateEmployeeDAO(EmployeeModel employeeModel);
    String deleteEmployeeDAO(int id);
}
