package com.expensetracker.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Standard JDBC connection string
    private static final String URL = "jdbc:mysql://localhost:3306/expense_tracker_db";
    
    // UPDATE THESE to match your local MySQL credentials
    private static final String USER = "root"; 
    private static final String PASSWORD = "root"; 

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load the MySQL JDBC Driver from the Maven dependency
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish the connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            
        } catch (ClassNotFoundException e) {
            System.out.println("Error: MySQL JDBC Driver not found. Did you update the Maven project?");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error: Failed to connect to the database. Check credentials or service status.");
            e.printStackTrace();
        }
        return connection;
    }
}