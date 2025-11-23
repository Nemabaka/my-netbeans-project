package za.eduvos.virtualclassroom.virtualclassroomsystem;

import java.util.*;
import java.io.*;

public class VirtualClassroomSystem {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        VirtualClassroomSystem system = new VirtualClassroomSystem();
        system.run();
    }
    
    public void run() {
        System.out.println("=== VIRTUAL CLASSROOM MANAGEMENT SYSTEM ===");
        System.out.println("Welcome to the Student Management System!");
        
        while (true) {
            displayMenu();
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    printAllStudents();
                    break;
                case "3":
                    saveStudentsToFile();
                    break;
                case "4":
                    loadStudentsFromFile();
                    break;
                case "5":
                    System.out.println("Thank you for using the system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option! Please choose 1, 2, 3, 4, or 5.");
            }
        }
    }
    
    private void displayMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Save Students to File");
        System.out.println("4. Load Students from File");
        System.out.println("5. Exit System");
        System.out.print("Enter your choice (1-5): ");
    }
    
    public void addStudent() {
        try {
            System.out.println("\n--- ADD NEW STUDENT ---");
            
            System.out.print("Enter Student ID: ");
            String studentID = scanner.nextLine().trim();
            
            System.out.print("Enter Full Name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Enter Email Address: ");
            String email = scanner.nextLine().trim();
            
            // Validate inputs
            validateStudentID(studentID);
            validateEmail(email);
            validateName(name);
            
            // Create new student object
            Student student = new Student(studentID, name, email);
            
            // Add to ArrayList
            students.add(student);
            
            // Success message
            System.out.println("✓ Student added successfully!");
            System.out.println("Added: " + student);
            
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
        }
    }
    
    private void validateStudentID(String studentID) {
        if (studentID.isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        if (!studentID.matches("\\d+")) {
            throw new IllegalArgumentException("Student ID must contain only numbers (0-9).");
        }
    }
    
    private void validateEmail(String email) {
        if (email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email must contain '@' symbol.");
        }
    }
    
    private void validateName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
    }
    
    public void printAllStudents() {
        if (students.isEmpty()) {
            System.out.println("\nNo students enrolled yet. Use option 1 to add students.");
            return;
        }
        
        System.out.println("\n=== ENROLLED STUDENTS ===");
        System.out.println("Total students: " + students.size());
        
        // Create table header
        System.out.println("+------------+-------------------+---------------------------+");
        System.out.println("| Student ID | Name              | Email                     |");
        System.out.println("+------------+-------------------+---------------------------+");
        
        // Display each student in table format
        for (Student student : students) {
            System.out.printf("| %-10s | %-17s | %-25s |\n", 
                student.getStudentID(), 
                student.getName(), 
                student.getEmail());
        }
        
        // Table footer
        System.out.println("+------------+-------------------+---------------------------+");
    }
    
    /**
     * Saves all students to a text file (Question 2.1)
     */
    public void saveStudentsToFile() {
        if (students.isEmpty()) {
            System.out.println("No students to save. Please add students first.");
            return;
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter("students.txt"))) {
            for (Student student : students) {
                writer.println(student.getStudentID() + "," + student.getName() + "," + student.getEmail());
            }
            System.out.println("✓ Students saved to file: students.txt");
            System.out.println("Total students saved: " + students.size());
            
        } catch (IOException e) {
            System.out.println("✗ Error saving students: " + e.getMessage());
        }
    }
    
    /**
     * Loads students from a text file (Question 2.1)
     */
    public void loadStudentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            students.clear(); // Clear current list
            String line;
            int count = 0;
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Student student = new Student(parts[0], parts[1], parts[2]);
                    students.add(student);
                    count++;
                }
            }
            System.out.println("✓ Students loaded from file: " + count + " students");
            
        } catch (FileNotFoundException e) {
            System.out.println("✗ No previous data found. Save students first.");
        } catch (IOException e) {
            System.out.println("✗ Error loading students: " + e.getMessage());
        }
    }
    
    /**
     * 3.3 Search ArrayList by name starting letter
     */
    public ArrayList<Student> searchStudentsByName(String startingLetter) {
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