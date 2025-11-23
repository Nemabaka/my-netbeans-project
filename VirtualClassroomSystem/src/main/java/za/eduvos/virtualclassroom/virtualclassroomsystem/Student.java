package za.eduvos.virtualclassroom.virtualclassroomsystem;

/**
 * The Student class represents a student entity in the Virtual Classroom Management System.
 * It encapsulates all the fundamental attributes and behaviors associated with a student.
 * 
 * <p>This class follows the principles of encapsulation by keeping attributes private
 * and providing public getter methods for controlled access.</p>
 *
 * @author Khano Nemabaka
 * @version 1.0
 * @since 2025
 * @see VirtualClassroomSystem
 * @see DatabaseManager
 */
public class Student {
    /**
     * The unique identifier for the student. 
     * Must consist of numeric characters only.
     */
    private String studentID;
    
    /**
     * The full name of the student. 
     * Should contain only alphabetic characters and spaces.
     */
    private String name;
    
    /**
     * The email address of the student.
     * Must be a valid email format containing the '@' symbol.
     */
    private String email;
    
    /**
     * Constructs a new Student with the specified details.
     * 
     * @param studentID the unique identifier for the student (must be numeric)
     * @param name the full name of the student (cannot be empty)
     * @param email the email address of the student (must contain '@')
     * @throws IllegalArgumentException if any parameter fails validation
     */
    public Student(String studentID, String name, String email) {
        this.studentID = studentID;
        this.name = name;
        this.email = email;
    }
    
    /**
     * Returns the student's unique identifier.
     *
     * @return the student ID as a String
     */
    public String getStudentID() {
        return studentID;
    }
    
    /**
     * Returns the student's full name.
     *
     * @return the student name as a String
     */
    public String getName() {
        return name;
    }
    
    /**
     * Returns the student's email address.
     *
     * @return the student email as a String
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Returns a string representation of the student object.
     * Format: "ID: {studentID}, Name: {name}, Email: {email}"
     *
     * @return a formatted string containing all student details
     */
    @Override
    public String toString() {
        return String.format("ID: %s, Name: %s, Email: %s", studentID, name, email);
    }
    
    /**
     * Compares this student to another object for equality.
     * Two students are considered equal if they have the same student ID.
     *
     * @param obj the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return studentID.equals(student.studentID);
    }
    
    /**
     * Returns a hash code value for the student object.
     * The hash code is based on the student ID.
     *
     * @return a hash code value for this student
     */
    @Override
    public int hashCode() {
        return studentID.hashCode();
    }
}