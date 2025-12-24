
package com.payroll.service;

import java.io.*;
import java.util.*;
import com.payroll.model.Employee;

public class FileService implements EmployeeRepository {

    private static final String FILE_NAME = "employees.csv";

    @Override
    public void saveEmployee(Employee emp) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(emp.toString());
            bw.newLine();
        } catch (Exception e) {
            System.out.println("Error saving to CSV: " + e.getMessage());
        }
    }

   @Override
    public List<Employee> readAllEmployees() {

        List<Employee> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty())
                    continue;

                String[] data = line.split(",");

                if (data.length != 7)
                    continue;

                Employee emp = new Employee(
                        Integer.parseInt(data[0]),
                        data[1],
                        Double.parseDouble(data[2]),
                        Double.parseDouble(data[3]),
                        Double.parseDouble(data[4]),
                        data[5],
                        data[6]);

                list.add(emp);
            }

        } catch (Exception e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }

        return list;
    }
}
