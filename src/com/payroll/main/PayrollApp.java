package com.payroll.main;

import java.util.*;
import com.payroll.model.Employee;
import com.payroll.service.EmployeeRepository;
import com.payroll.service.FileService;
import com.payroll.service.EmployeeDAO;
import com.payroll.service.PayrollService;
import com.payroll.service.ValidationService;

public class PayrollApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PayrollService payrollService = new PayrollService();
        ValidationService validator = new ValidationService();

        // Choose CSV or MySQL
        System.out.println("======================================");
        System.out.println(" Select Storage Method ");
        System.out.println(" 1. CSV File");
        System.out.println(" 2. MySQL Database");
        System.out.println("======================================");
        System.out.print("Enter choice: ");
        int storageChoice = sc.nextInt();
        sc.nextLine();

        EmployeeRepository repo;

        if (storageChoice == 1) {
            repo = new FileService();
            System.out.println("Using CSV Storage...");
        } else {
            repo = new EmployeeDAO();
            System.out.println("Using MySQL Storage...");
        }

        // Main Menu
        while (true) {

            System.out.println("\n--- Employee Payroll System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Calculate Salary");
            System.out.println("3. View Employee Summary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Basic Pay: ");
                        double basic = sc.nextDouble();

                        System.out.print("Enter Allowance: ");
                        double allow = sc.nextDouble();

                        System.out.print("Enter Deduction: ");
                        double ded = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();

                        List<String> errors = validator.validateAll(
                                name, email, phone, basic, allow, ded);

                        if (!errors.isEmpty()) {
                            System.out.println("\nPlease fix the following errors:");
                            for (String err : errors) System.out.println("- " + err);
                            break;
                        }

                        Employee emp = new Employee(id, name, basic, allow, ded, email, phone);

                        // Save to CSV or DB
                        repo.saveEmployee(emp);

                        System.out.println("Employee added successfully!");

                    } catch (Exception e) {
                        System.out.println("ERROR: " + e.getMessage());
                        sc.nextLine();
                    }
                    break;

                case 2:
                    List<Employee> all = repo.readAllEmployees();

                    if (all.isEmpty()) {
                        System.out.println("No employees found!");
                        break;
                    }

                    System.out.println("\n--- Salary Report ---");
                    for (Employee e : all) {
                        double salary = payrollService.calculateNetSalary(e);
                        System.out.println(e.getEmpId() + " - " + e.getName() + " : " + salary);
                    }
                    break;

                case 3:
                    List<Employee> list = repo.readAllEmployees();

                    if (list.isEmpty()) {
                        System.out.println("No employees found!");
                        break;
                    }

                    System.out.println("\n=================================================");
                    System.out.println("                 EMPLOYEE SUMMARY                ");
                    System.out.println("=================================================");

                    System.out.printf("%-10s %-20s %-10s %-10s %-10s %-25s %-15s\n",
                            "ID", "Name", "Basic", "Allow", "Ded", "Email", "Phone");

                    System.out.println("-------------------------------------------------------------------------------------------");

                    for (Employee e : list) {
                        System.out.printf("%-10d %-20s %-10.2f %-10.2f %-10.2f %-25s %-15s\n",
                                e.getEmpId(),
                                e.getName(),
                                e.getBasicPay(),
                                e.getAllowance(),
                                e.getDeduction(),
                                e.getEmail(),
                                e.getPhone());
                    }

                    System.out.println("===========================================================================================\n");
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
            
        }
        
    }
    
}
