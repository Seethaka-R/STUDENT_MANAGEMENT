package com.studentmgmt;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * StudentService Class
 * 
 * Handles all business logic and ArrayList operations for Student records.
 * Provides methods for CRUD operations (Create, Read, Update, Delete) and
 * additional operations like search and sorting.
 * 
 * @author Advanced Java Assignment
 * @version 1.0
 */
public class StudentService {
    // ArrayList to store all student records
    private ArrayList<Student> students;

    /**
     * Constructor to initialize the StudentService
     * Creates an empty ArrayList for storing students
     */
    public StudentService() {
        students = new ArrayList<>();
    }

    // ==================== ADD OPERATION ====================

    /**
     * Add a new student to the system
     * 
     * @param student Student object to be added
     * @return true if student is added successfully, false otherwise
     */
    public boolean addStudent(Student student) {
        try {
            // Validate that student object is not null
            if (student == null) {
                System.out.println("❌ Error: Student object cannot be null!");
                return false;
            }

            // Check if student with same ID already exists
            if (isStudentIdExists(student.getStudentId())) {
                System.out.println("❌ Error: Student with ID " + student.getStudentId() + " already exists!");
                return false;
            }

            // Add student to ArrayList
            students.add(student);
            
            // Sort students by ID automatically after adding
            students.sort(Comparator.comparing(Student::getStudentId));
            
            System.out.println("✅ Student added successfully!");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Error while adding student: " + e.getMessage());
            return false;
        }
    }

    // ==================== VIEW OPERATION ====================

    /**
     * Display all students in the system
     * Shows a formatted table of all student records
     */
    public void displayAllStudents() {
        try {
            // Check if any students exist
            if (students.isEmpty()) {
                System.out.println("\n📋 No students found in the system!");
                return;
            }

            // Display header
            System.out.println("\n" + "=".repeat(100));
            System.out.println("📚 ALL STUDENTS RECORD");
            System.out.println("=".repeat(100));

            // Display each student
            int count = 1;
            for (Student student : students) {
                System.out.printf("%d. %s\n", count++, student.toString());
            }

            System.out.println("=".repeat(100));
            System.out.println("Total Students: " + students.size() + "\n");
        } catch (Exception e) {
            System.out.println("❌ Error while displaying students: " + e.getMessage());
        }
    }

    // ==================== SEARCH OPERATION ====================

    /**
     * Search for a student by their ID
     * 
     * @param studentId The ID of the student to search for
     * @return Student object if found, null otherwise
     */
    public Student searchStudentById(int studentId) {
        try {
            // Iterate through students to find matching ID
            for (Student student : students) {
                if (student.getStudentId() == studentId) {
                    return student;
                }
            }
            // Return null if student not found
            return null;
        } catch (Exception e) {
            System.out.println("❌ Error while searching: " + e.getMessage());
            return null;
        }
    }

    /**
     * Helper method to check if a student ID already exists
     * 
     * @param studentId The ID to check
     * @return true if ID exists, false otherwise
     */
    private boolean isStudentIdExists(int studentId) {
        return searchStudentById(studentId) != null;
    }

    // ==================== UPDATE OPERATION ====================

    /**
     * Update a student's information
     * 
     * @param studentId ID of the student to update
     * @param name New name (can be empty to skip)
     * @param age New age (0 to skip)
     * @param department New department (empty to skip)
     * @param marks New marks (-1 to skip)
     * @return true if update successful, false otherwise
     */
    public boolean updateStudent(int studentId, String name, int age, String department, double marks) {
        try {
            // Search for student with given ID
            Student student = searchStudentById(studentId);

            if (student == null) {
                System.out.println("❌ Student with ID " + studentId + " not found!");
                return false;
            }

            // Update only non-empty fields
            if (name != null && !name.trim().isEmpty()) {
                student.setName(name);
            }
            if (age > 0) {
                student.setAge(age);
            }
            if (department != null && !department.trim().isEmpty()) {
                student.setDepartment(department);
            }
            if (marks >= 0 && marks <= 100) {
                student.setMarks(marks);
            }

            System.out.println("✅ Student updated successfully!");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Error while updating student: " + e.getMessage());
            return false;
        }
    }

    // ==================== DELETE OPERATION ====================

    /**
     * Delete a student from the system
     * 
     * @param studentId ID of the student to delete
     * @return true if deletion successful, false otherwise
     */
    public boolean deleteStudent(int studentId) {
        try {
            // Search for student with given ID
            Student student = searchStudentById(studentId);

            if (student == null) {
                System.out.println("❌ Student with ID " + studentId + " not found!");
                return false;
            }

            // Remove student from ArrayList
            students.remove(student);
            System.out.println("✅ Student deleted successfully!");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Error while deleting student: " + e.getMessage());
            return false;
        }
    }

    // ==================== SORT OPERATIONS ====================

    /**
     * Sort students by name in alphabetical order (A to Z)
     * Uses Comparator interface for sorting
     */
    public void sortByName() {
        try {
            if (students.isEmpty()) {
                System.out.println("\n📋 No students to sort!");
                return;
            }

            // Use Comparator to sort by name
            students.sort(Comparator.comparing(Student::getName));
            System.out.println("\n✅ Students sorted by name (A-Z)!");
            displayAllStudents();
        } catch (Exception e) {
            System.out.println("❌ Error while sorting by name: " + e.getMessage());
        }
    }

    /**
     * Sort students by marks in descending order (Highest to Lowest)
     * Uses Comparator interface for sorting
     */
    public void sortByMarks() {
        try {
            if (students.isEmpty()) {
                System.out.println("\n📋 No students to sort!");
                return;
            }

            // Use Comparator to sort by marks in reverse order (highest first)
            students.sort(Comparator.comparingDouble(Student::getMarks).reversed());
            System.out.println("\n✅ Students sorted by marks (Highest to Lowest)!");
            displayAllStudents();
        } catch (Exception e) {
            System.out.println("❌ Error while sorting by marks: " + e.getMessage());
        }
    }

    // ==================== GETTER METHODS ====================

    /**
     * Get the total number of students
     * 
     * @return Number of students in the system
     */
    public int getTotalStudents() {
        return students.size();
    }

    /**
     * Get all students (for testing purposes)
     * 
     * @return ArrayList of all students
     */
    public ArrayList<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
}
