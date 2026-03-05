package com.kovanlabs.employeemanagementsystem.service;

import com.kovanlabs.employeemanagementsystem.dao.EmployeeDAO;
import com.kovanlabs.employeemanagementsystem.model.EmployeeModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    @Autowired
    EmployeeDAO employeeDAO;

    @Override
    public String addEmployeeService(EmployeeModel employeeModel) {
        return employeeDAO.addEmployeeDAO(employeeModel);

    }

    @Override
    public List<EmployeeModel> viewEmployeeService() {
        return employeeDAO.viewEmployeeDAO();
    }

    @Override
    public String updateEmployeeService(EmployeeModel employeeModel) {
        return employeeDAO.updateEmployeeDAO(employeeModel);
    }

    @Override
    public String deleteEmployeeService(int id) {
        return employeeDAO.deleteEmployeeDAO(id);
    }

}
