package com.svps.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL ="jdbc:oracle:thin:@//localhost:1521/ORCL"; // Update if needed
    private static final String USERNAME = "MYDB"; // 🔁 Replace with your Oracle username
    private static final String PASSWORD = "9348"; // 🔁 Replace with your Oracle password

    static {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Oracle JDBC Driver not found.");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            System.err.println("❌ Failed to connect to Oracle DB: " + e.getMessage());
            return null;
        }
    }
}


