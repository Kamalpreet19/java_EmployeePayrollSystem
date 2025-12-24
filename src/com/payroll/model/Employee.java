package com.payroll.model;

public class Employee {

    private int empId;
    private String name;
    private double basicPay;
    private double allowance;
    private double deduction;
    private String email;
    private String phone;

    public Employee(int empId, String name, double basicPay, double allowance,
                    double deduction, String email, String phone) {
        this.empId = empId;
        this.name = name;
        this.basicPay = basicPay;
        this.allowance = allowance;
        this.deduction = deduction;
        this.email = email;
        this.phone = phone;
    }
    public int getEmpId() { 
        return empId;
     }
    public String getName() { 
        return name; 
    }
    public double getBasicPay() {
         return basicPay; 
        }
    public double getAllowance() { 
        return allowance; }
    public double getDeduction() { return deduction;

     }
    public String getEmail() { 
        return email; 
    }
    public String getPhone() { 
        return phone; 
    }

    @Override
    public String toString() {
        return empId + "," + name + "," + basicPay + "," + allowance + "," +
               deduction + "," + email + "," + phone;
    }
}
