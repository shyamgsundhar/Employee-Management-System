package com.kovanlabs.employeemanagementsystem.dao;

import com.kovanlabs.employeemanagementsystem.model.EmployeeModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO{

    @Autowired
    private DataSource dataSource;

    @Override
    public String addEmployeeDAO(EmployeeModel employeeModel) {
        try {
            Connection connection = dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO EMPLOYEE VALUES (?,?,?,?)");
            preparedStatement.setInt(1,employeeModel.getId());
            preparedStatement.setString(2,employeeModel.getName());
            preparedStatement.setString(3,employeeModel.getDepartment());
            preparedStatement.setDouble(4,employeeModel.getSalary());
            preparedStatement.executeUpdate();
            System.out.println("Inserted");
        } catch (SQLException e) {
            System.out.println("Nope");
            throw new RuntimeException(e);
        }
        return "Inserted Data";
    }

    @Override
    public List<EmployeeModel> viewEmployeeDAO() {
        ArrayList<EmployeeModel> employeeModelArrayList = new ArrayList<>();
        String sql = "SELECT * FROM EMPLOYEE";
        try(Connection connection = dataSource.getConnection();
        PreparedStatement preparedStatement= connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();
        ) {
            while (rs.next()){
                EmployeeModel employeeModel = new EmployeeModel();
                employeeModel.setId(rs.getInt("id"));
                employeeModel.setName(rs.getString("name"));
                employeeModel.setDepartment(rs.getString("department"));
                employeeModel.setSalary(rs.getDouble("salary"));
                employeeModelArrayList.add(employeeModel);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return employeeModelArrayList;
    }

    @Override
    public String updateEmployeeDAO(EmployeeModel employeeModel) {
        String sql = "UPDATE EMPLOYEE SET name=?, department=?, salary=? WHERE id=?";

        try(Connection connection = dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, employeeModel.getName());
            preparedStatement.setString(2, employeeModel.getDepartment());
            preparedStatement.setDouble(3, employeeModel.getSalary());
            preparedStatement.setInt(4, employeeModel.getId());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return "Employee Updated";
    }

    @Override
    public String deleteEmployeeDAO(int id) {

        String sql = "DELETE FROM EMPLOYEE WHERE id=?";

        try(Connection connection = dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);

            int rows = preparedStatement.executeUpdate();

            if(rows > 0){
                return "Employee Deleted";
            }else{
                return "Employee Not Found";
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
