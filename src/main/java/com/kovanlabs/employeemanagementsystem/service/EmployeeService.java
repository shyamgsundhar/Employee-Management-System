package com.kovanlabs.employeemanagementsystem.service;

import com.kovanlabs.employeemanagementsystem.model.EmployeeModel;

import java.util.List;

public interface EmployeeService {
    String addEmployeeService(EmployeeModel employeeModel);
    List<EmployeeModel> viewEmployeeService();
    String updateEmployeeService(EmployeeModel employeeModel);
    String deleteEmployeeService(int id);
}
