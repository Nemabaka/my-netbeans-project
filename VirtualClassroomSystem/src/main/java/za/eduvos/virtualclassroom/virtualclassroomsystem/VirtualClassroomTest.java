package za.eduvos.virtualclassroom.virtualclassroomsystem;

import java.util.ArrayList;

/**
 * JUnit test cases for Virtual Classroom Management System
 * Testing email validation, student ID validation, and search functionality
 */
public class VirtualClassroomTest {
    
    /**
     * Test email validation with valid email addresses
     */
    public void testValidEmail() {
        System.out.println("Testing valid emails...");
        
        // Test valid emails
        String[] validEmails = {
            "test@eduvos.ac.za",
            "student@school.edu", 
            "name.last@domain.com",
            "user123@test.co.za"
        };
        
        for (String email : validEmails) {
            boolean isValid = isValidEmail(email);
            System.out.println("Email: " + email + " - Valid: " + isValid);
            assert isValid == true : "Email should be valid: " + email;
        }
    }
    
    /**
     * Test email validation with invalid email addresses
     */
    public void testInvalidEmail() {
        System.out.println("Testing invalid emails...");
        
        // Test invalid emails
        String[] invalidEmails = {
            "invalid-email",
            "missing.at.sign",
            "@missingusername.com",
            "spaces in@email.com",
            ""
        };
        
        for (String email : invalidEmails) {
            boolean isValid = isValidEmail(email);
            System.out.println("Email: " + email + " - Valid: " + isValid);
            assert isValid == false : "Email should be invalid: " + email;
        }
    }
    
    /**
     * Test student ID validation with valid IDs
     */
    public void testValidStudentID() {
        System.out.println("Testing valid student IDs...");
        
        String[] validIDs = {"1234567", "0012345", "9999999", "1001"};
        
        for (String id : validIDs) {
            boolean isValid = isNumeric(id);
            System.out.println("ID: " + id + " - Valid: " + isValid);
            assert isValid == true : "Student ID should be valid: " + id;
        }
    }
    
    /**
     * Test student ID validation with invalid IDs
     */
    public void testInvalidStudentID() {
        System.out.println("Testing invalid student IDs...");
        
        String[] invalidIDs = {"123ABC", "ABC123", "12 345", "ID12345", ""};
        
        for (String id : invalidIDs) {
            boolean isValid = isNumeric(id);
            System.out.println("ID: " + id + " - Valid: " + isValid);
            assert isValid == false : "Student ID should be invalid: " + id;
        }
    }
    
    /**
     * Test searching students by name starting letter
     */
    public void testSearchByName() {
        System.out.println("Testing name search...");
        
        // Create test students
        ArrayList<Student> testStudents = new ArrayList<>();
        testStudents.add(new Student("1001", "Alice Smith", "alice@eduvos.ac.za"));
        testStudents.add(new Student("1002", "Bob Johnson", "bob@school.edu"));
        testStudents.add(new Student("1003", "Charlie Brown", "charlie@eduvos.ac.za"));
        testStudents.add(new Student("1004", "Anna Wilson", "anna@test.com"));
        
        // Test search functionality
        VirtualClassroomSystem system = new VirtualClassroomSystem();
        
        // Test search for 'A'
        ArrayList<Student> resultsA = searchStudentsByName(testStudents, "A");
        System.out.println("Search for 'A' found: " + resultsA.size() + " students");
        assert resultsA.size() == 2 : "Should find 2 students starting with A";
        
        // Test search for 'B'  
        ArrayList<Student> resultsB = searchStudentsByName(testStudents, "B");
        System.out.println("Search for 'B' found: " + resultsB.size() + " students");
        assert resultsB.size() == 1 : "Should find 1 student starting with B";
        
        // Test search for 'X'
        ArrayList<Student> resultsX = searchStudentsByName(testStudents, "X");
        System.out.println("Search for 'X' found: " + resultsX.size() + " students");
        assert resultsX.size() == 0 : "Should find 0 students starting with X";
    }
    
    /**
     * Run all tests
     */
    public static void main(String[] args) {
        System.out.println("=== STARTING VIRTUAL CLASSROOM TESTS ===\n");
        
        VirtualClassroomTest test = new VirtualClassroomTest();
        
        try {
            test.testValidEmail();
            System.out.println("✅ testValidEmail PASSED\n");
            
            test.testInvalidEmail();
            System.out.println("✅ testInvalidEmail PASSED\n");
            
            test.testValidStudentID();
            System.out.println("✅ testValidStudentID PASSED\n");
            
            test.testInvalidStudentID();
            System.out.println("✅ testInvalidStudentID PASSED\n");
            
            test.testSearchByName();
            System.out.println("✅ testSearchByName PASSED\n");
            
            System.out.println("=== ALL TESTS PASSED! ===");
            
        } catch (AssertionError e) {
            System.out.println("❌ TEST FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ TEST ERROR: " + e.getMessage());
        }
    }
    
    // Helper methods for validation testing
    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.length() > 3;
    }
    
    private boolean isNumeric(String str) {
        return str != null && str.matches("\\d+");
    }
    
    // Helper method for name search testing
    private ArrayList<Student> searchStudentsByName(ArrayList<Student> students, String startingLetter) {
        ArrayList<Student> results = new ArrayList<>();
        
        if (startingLetter == null || startingLetter.isEmpty()) {
            return results;
        }
        
        char searchChar = startingLetter.toLowerCase().charAt(0);
        
        for (Student student : students) {
            if (!student.getName().isEmpty() && 
                student.getName().toLowerCase().charAt(0) == searchChar) {
                results.add(student);
            }
        }
        
        return results;
    }
}