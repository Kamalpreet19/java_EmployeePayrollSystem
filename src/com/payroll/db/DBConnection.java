
package com.payroll.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/payroll_db";
    private static final String USER = "root";         
    private static final String PASS = "root"; 

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connected to MySQL successfully!");
            return conn;
        } catch (Exception e) {
            System.out.println("MySQL Connection Failed: " + e.getMessage());
            return null;
        }
    }
}
