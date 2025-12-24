
package com.payroll.service;

import com.payroll.model.Employee;
import com.payroll.db.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO implements EmployeeRepository {

    @Override
    public void saveEmployee(Employee emp) {

        String sql = "INSERT INTO employees(emp_id, name, basic_pay, allowance, deduction, email, phone) VALUES (?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setDouble(3, emp.getBasicPay());
            ps.setDouble(4, emp.getAllowance());
            ps.setDouble(5, emp.getDeduction());
            ps.setString(6, emp.getEmail());
            ps.setString(7, emp.getPhone());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error saving to DB: " + e.getMessage());
        }
    }

    @Override
    public List<Employee> readAllEmployees() {

        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Employee emp = new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("name"),
                        rs.getDouble("basic_pay"),
                        rs.getDouble("allowance"),
                        rs.getDouble("deduction"),
                        rs.getString("email"),
                        rs.getString("phone")
                );

                list.add(emp);
            }

        } catch (Exception e) {
            System.out.println("Error reading DB: " + e.getMessage());
        }

        return list;
    }
}
