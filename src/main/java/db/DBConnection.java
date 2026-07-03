package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db?serverTimezone=UTC&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "dbms";

    static {
        try {
            // Load MySQL driver explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("[DBConnection] MySQL JDBC Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            System.err.println("[DBConnection] ERROR: Failed to load MySQL JDBC Driver");
            System.err.println("[DBConnection] Make sure mysql-connector-j is in classpath");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            System.out.println("[DBConnection] Attempting connection: " + URL);
            System.out.println("[DBConnection] User: " + USER);
            
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            
            if (conn != null) {
                System.out.println("[DBConnection] ✓ Connection SUCCESS");
                return conn;
            } else {
                System.err.println("[DBConnection] Connection returned null");
                return null;
            }
        } catch (SQLException e) {
            System.err.println("[DBConnection] ✗ SQL Connection FAILED");
            System.err.println("[DBConnection] Error Code: " + e.getErrorCode());
            System.err.println("[DBConnection] SQL State: " + e.getSQLState());
            System.err.println("[DBConnection] Message: " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            System.err.println("[DBConnection] ✗ Unexpected error: " + e.getClass().getName());
            System.err.println("[DBConnection] Message: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}