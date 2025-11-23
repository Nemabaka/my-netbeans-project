package za.eduvos.virtualclassroom.virtualclassroomsystem;

import java.sql.*;
import java.util.ArrayList;

public class DatabaseManager {
    private static final String URL = "jdbc:mysql://localhost:3306/virtual_classroom";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Baks%10111";
    
    private Connection connection;
    
    public DatabaseManager() {
        // Load MySQL driver manually
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL Driver not found: " + e.getMessage());
            return;
        }
        connect();
    }
    
    private void connect() {
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✅ MySQL Connected Successfully!");
        } catch (SQLException e) {
            System.out.println("❌ MySQL Connection Failed: " + e.getMessage());
        }
    }
    
    // 3.2 Insert student into database
    public boolean insertStudent(Student student) {
        String sql = "INSERT INTO students (student_id, name, email) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getStudentID());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getEmail());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.out.println("❌ Error inserting student: " + e.getMessage());
            return false;
        }
    }
    
    // 3.2 Query students by email domain
    public ArrayList<Student> getStudentsByEmailDomain(String domain) {
        ArrayList<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE email LIKE ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, "%" + domain);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Student student = new Student(
                    rs.getString("student_id"),
                    rs.getString("name"),
                    rs.getString("email")
                );
                students.add(student);
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error querying students: " + e.getMessage());
        }
        
        return students;
    }
    
    public void close() {
        try {
            if (connection != null) {
                connection.close();
                System.out.println("✅ Database connection closed.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error closing connection: " + e.getMessage());
        }
    }
}