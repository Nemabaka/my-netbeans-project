package za.eduvos.virtualclassroom.virtualclassroomsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class VirtualClassroomGUI extends JFrame {
    private ArrayList<Student> students = new ArrayList<>();
    
    // GUI Components
    private JTextField idField, nameField, emailField, domainField;
    private JTextArea displayArea;
    private JButton addButton, saveButton, loadButton, clearButton;
    private JButton saveToDBButton, searchDomainButton;
    private JLabel statusLabel;
    
    public VirtualClassroomGUI() {
        initializeGUI();
        loadStudentsFromFile(); // Load existing data on startup
    }
    
    private void initializeGUI() {
        setTitle("Virtual Classroom Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 600);
        setLocationRelativeTo(null);
        
        createComponents();
        setupLayout();
        setupEventHandlers();
        
        setVisible(true);
    }
    
    private void createComponents() {
        // Text fields
        idField = new JTextField(15);
        nameField = new JTextField(15);
        emailField = new JTextField(15);
        domainField = new JTextField(10);
        
        // Display area
        displayArea = new JTextArea(15, 50);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        // Buttons
        addButton = new JButton("Add Student");
        saveButton = new JButton("Save to File");
        loadButton = new JButton("Load from File");
        clearButton = new JButton("Clear Fields");
        saveToDBButton = new JButton("Save to DB");
        searchDomainButton = new JButton("Search Domain");
        
        // Status label
        statusLabel = new JLabel("Ready to use");
        statusLabel.setBorder(BorderFactory.createLoweredBevelBorder());
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        
        // Input panel
        JPanel inputPanel = createInputPanel();
        add(inputPanel, BorderLayout.NORTH);
        
        // Display panel
        JPanel displayPanel = createDisplayPanel();
        add(displayPanel, BorderLayout.CENTER);
        
        // Status panel
        add(statusLabel, BorderLayout.SOUTH);
        
        // Add padding
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        
        panel.add(new JLabel("Student ID:"));
        panel.add(idField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        
        // Database section
        panel.add(new JLabel("Search Domain:"));
        JPanel domainPanel = new JPanel(new FlowLayout());
        domainPanel.add(domainField);
        domainPanel.add(searchDomainButton);
        panel.add(domainPanel);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(saveToDBButton);
        
        panel.add(new JLabel());
        panel.add(buttonPanel);
        
        return panel;
    }
    
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student List"));
        
        JScrollPane scrollPane = new JScrollPane(displayArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void setupEventHandlers() {
        addButton.addActionListener(e -> addStudent());
        saveButton.addActionListener(e -> saveStudentsToFile());
        loadButton.addActionListener(e -> loadStudentsFromFile());
        clearButton.addActionListener(e -> clearFields());
        saveToDBButton.addActionListener(e -> saveAllToDatabase());
        searchDomainButton.addActionListener(e -> searchByDomain());
        
        // Enter key support for quick data entry
        emailField.addActionListener(e -> addStudent());
    }
    
    private void addStudent() {
        try {
            String studentID = idField.getText().trim();
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            
            // Validate inputs
            validateInputs(studentID, name, email);
            
            // Create and add student
            Student student = new Student(studentID, name, email);
            students.add(student);
            
            // Update display
            updateDisplay();
            clearFields();
            setStatus("Student added: " + name);
            
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), 
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void validateInputs(String studentID, String name, String email) {
        if (studentID.isEmpty() || name.isEmpty() || email.isEmpty()) {
            throw new IllegalArgumentException("All fields must be filled.");
        }
        if (!studentID.matches("\\d+")) {
            throw new IllegalArgumentException("Student ID must contain only numbers.");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email must contain '@' symbol.");
        }
    }
    
    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("Total students: ").append(students.size()).append("\n\n");
        
        if (students.isEmpty()) {
            sb.append("No students enrolled.");
        } else {
            sb.append(String.format("%-12s %-20s %-30s\n", "Student ID", "Name", "Email"));
            sb.append("-".repeat(65)).append("\n");
            
            for (Student student : students) {
                sb.append(String.format("%-12s %-20s %-30s\n", 
                    student.getStudentID(), student.getName(), student.getEmail()));
            }
        }
        
        displayArea.setText(sb.toString());
    }
    
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        idField.requestFocus();
    }
    
    private void setStatus(String message) {
        statusLabel.setText(message);
    }
    
    // File operations (Question 2.1)
    private void saveStudentsToFile() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students to save.", 
                "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter("students.txt"))) {
            for (Student student : students) {
                writer.println(student.getStudentID() + "," + student.getName() + "," + student.getEmail());
            }
            setStatus("Students saved to file successfully.");
            JOptionPane.showMessageDialog(this, 
                students.size() + " students saved to students.txt", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IOException e) {
            setStatus("Error saving students: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage(),
                "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadStudentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            students.clear();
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
            
            updateDisplay();
            setStatus("Students loaded from file: " + count + " students");
            JOptionPane.showMessageDialog(this, 
                count + " students loaded from file", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (FileNotFoundException e) {
            setStatus("No previous data found.");
            JOptionPane.showMessageDialog(this, 
                "No previous data found. Save students first.", 
                "Info", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            setStatus("Error loading students: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Error loading file: " + e.getMessage(),
                "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Database operations (Question 3.2)
    private void saveAllToDatabase() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students to save to database.", 
                "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        DatabaseManager dbManager = new DatabaseManager();
        int savedCount = 0;
        
        for (Student student : students) {
            if (dbManager.insertStudent(student)) {
                savedCount++;
            }
        }
        
        dbManager.close();
        setStatus("Saved " + savedCount + " students to database.");
        JOptionPane.showMessageDialog(this, 
            savedCount + " students saved to database", 
            "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void searchByDomain() {
        String domain = domainField.getText().trim();
        if (domain.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a domain (e.g., @eduvos.ac.za)");
            return;
        }
        
        DatabaseManager dbManager = new DatabaseManager();
        ArrayList<Student> domainStudents = dbManager.getStudentsByEmailDomain(domain);
        dbManager.close();
        
        displaySearchResults(domainStudents, "Students with domain: " + domain);
    }
    
    private void displaySearchResults(ArrayList<Student> results, String title) {
        JDialog resultsDialog = new JDialog(this, "Search Results", true);
        resultsDialog.setSize(500, 400);
        resultsDialog.setLocationRelativeTo(this);
        
        JTextArea resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        resultsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        StringBuilder sb = new StringBuilder();
        sb.append(title).append("\n");
        sb.append("Found: ").append(results.size()).append(" students\n\n");
        
        if (results.isEmpty()) {
            sb.append("No students found.");
        } else {
            for (Student student : results) {
                sb.append(student.toString()).append("\n");
            }
        }
        
        resultsArea.setText(sb.toString());
        resultsDialog.add(new JScrollPane(resultsArea));
        resultsDialog.setVisible(true);
    }
    
    public static void main(String[] args) {
        // Set system look and feel - FIXED VERSION
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and show GUI
        SwingUtilities.invokeLater(() -> new VirtualClassroomGUI());
    }
}