package za.eduvos.virtualclassroom.virtualclassroomsystem;

import java.sql.*;

public class TestMySQLConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/virtual_classroom";
        String username = "root";
        String password = "Baks%10111";
        
        try {
            // Manually load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("✅ SUCCESS: MySQL is connected!");
            connection.close();
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ FAILED: " + e.getMessage());
        }
    }
}