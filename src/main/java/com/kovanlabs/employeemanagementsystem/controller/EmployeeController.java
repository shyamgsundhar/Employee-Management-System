package com.kovanlabs.employeemanagementsystem.controller;

import com.kovanlabs.employeemanagementsystem.model.EmployeeModel;
import com.kovanlabs.employeemanagementsystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/view")
    public List<EmployeeModel> viewEmployeeController(){
        return employeeService.viewEmployeeService();
    }

    @PostMapping("/add")
    public String addEmployeeController(EmployeeModel employeeModel){
        return employeeService.addEmployeeService(employeeModel);
    }

    @PutMapping("/update")
    public String updateEmployeeController(@RequestBody EmployeeModel employeeModel){
        return employeeService.updateEmployeeService(employeeModel);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployeeController(@PathVariable("id") int id){
        return employeeService.deleteEmployeeService(id);
    }

}
