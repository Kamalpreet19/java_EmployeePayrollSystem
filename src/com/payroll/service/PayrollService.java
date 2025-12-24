
package com.payroll.service;

import com.payroll.model.Employee;

public class PayrollService {

    public double calculateNetSalary(Employee emp) {
        return emp.getBasicPay() + emp.getAllowance() - emp.getDeduction();
    }
}
