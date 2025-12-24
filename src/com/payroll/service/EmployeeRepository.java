
package com.payroll.service;

import com.payroll.model.Employee;
import java.util.List;

public interface EmployeeRepository {
    void saveEmployee(Employee emp);
    List<Employee> readAllEmployees();
}
