package com.studentmgmt;

import java.util.Scanner;

/**
 * Main Class - Student Management System
 * 
 * Entry point of the application. Provides a menu-driven console interface
 * for managing student records. Uses Switch-Case for menu selection and
 * Scanner for user input with proper validation.
 * 
 * @author Advanced Java Assignment
 * @version 1.0
 */
public class Main {
    // Create a StudentService object to manage all operations
    private static StudentService service = new StudentService();

    // Scanner object for user input
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Main method - Entry point of the program
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("\n✨ Welcome to Student Management System ✨\n");

        // Running the application continuously until user exits
        boolean running = true;

        while (running) {
            displayMenu();
            try {
                System.out.print("\n👉 Enter your choice (1-8): ");

                // Check if input is a valid integer
                if (!scanner.hasNextInt()) {
                    System.out.println("\n❌ Invalid input! Please enter a number between 1 and 8.\n");
                    scanner.nextLine(); // Clear the invalid input
                    continue;
                }

                int choice = scanner.nextInt();
                scanner.nextLine(); // Clear the newline character from buffer

                // Switch-Case menu structure
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        deleteStudent();
                        break;
                    case 6:
                        sortByName();
                        break;
                    case 7:
                        sortByMarks();
                        break;
                    case 8:
                        running = false;
                        System.out.println("\n👋 Thank you for using Student Management System!");
                        System.out.println("Goodbye! 😊\n");
                        break;
                    default:
                        System.out.println("\n❌ Invalid choice! Please enter a number between 1 and 8.\n");
                }
            } catch (Exception e) {
                System.out.println("\n❌ An error occurred: " + e.getMessage());
                scanner.nextLine(); // Clear the invalid input
            }
        }

        // Close scanner resource
        scanner.close();
    }

    // ==================== MENU DISPLAY ====================

    /**
     * Display the main menu
     */
    private static void displayMenu() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  🎓 STUDENT MANAGEMENT SYSTEM 🎓      ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  1️⃣  Add Student                      ║");
        System.out.println("║  2️⃣  View All Students                ║");
        System.out.println("║  3️⃣  Search Student (by ID)           ║");
        System.out.println("║  4️⃣  Update Student Details           ║");
        System.out.println("║  5️⃣  Delete Student Record            ║");
        System.out.println("║  6️⃣  Sort Students by Name            ║");
        System.out.println("║  7️⃣  Sort Students by Marks           ║");
        System.out.println("║  8️⃣  Exit Program                     ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    // ==================== OPERATION 1: ADD STUDENT ====================

    /**
     * Add a new student to the system
     * Takes input from user and validates all fields
     */
    private static void addStudent() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("➕ ADD NEW STUDENT");
        System.out.println("=".repeat(50));

        try {
            // Input Student ID
            System.out.print("Enter Student ID: ");
            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid Student ID! Please enter a valid integer.");
                scanner.nextLine();
                return;
            }
            int studentId = scanner.nextInt();
            scanner.nextLine();

            // Validate Student ID
            if (studentId <= 0) {
                System.out.println("❌ Student ID must be positive!");
                return;
            }

            // Input Student Name
            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine().trim();

            // Validate Name
            if (name.isEmpty() || name.length() < 2) {
                System.out.println("❌ Name must be at least 2 characters long!");
                return;
            }

            // Input Age
            System.out.print("Enter Age: ");
            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid Age! Please enter a valid integer.");
                scanner.nextLine();
                return;
            }
            int age = scanner.nextInt();
            scanner.nextLine();

            // Validate Age
            if (age < 15 || age > 100) {
                System.out.println("❌ Age must be between 15 and 100!");
                return;
            }

            // Input Department
            System.out.print("Enter Department (e.g., CSE, ECE, ME): ");
            String department = scanner.nextLine().trim();

            // Validate Department
            if (department.isEmpty()) {
                System.out.println("❌ Department cannot be empty!");
                return;
            }

            // Input Marks
            System.out.print("Enter Marks (0-100): ");
            if (!scanner.hasNextDouble()) {
                System.out.println("❌ Invalid Marks! Please enter a valid number.");
                scanner.nextLine();
                return;
            }
            double marks = scanner.nextDouble();
            scanner.nextLine();

            // Validate Marks
            if (marks < 0 || marks > 100) {
                System.out.println("❌ Marks must be between 0 and 100!");
                return;
            }

            // Create Student object and add to service
            Student student = new Student(studentId, name, age, department, marks);
            service.addStudent(student);

        } catch (Exception e) {
            System.out.println("❌ Error while adding student: " + e.getMessage());
            scanner.nextLine();
        }
        System.out.println();
    }

    // ==================== OPERATION 2: VIEW ALL STUDENTS ====================

    /**
     * Display all students in the system
     */
    private static void viewAllStudents() {
        System.out.println();
        service.displayAllStudents();
    }

    // ==================== OPERATION 3: SEARCH STUDENT ====================

    /**
     * Search for a student by ID and display their details
     */
    private static void searchStudent() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔍 SEARCH STUDENT BY ID");
        System.out.println("=".repeat(50));

        try {
            System.out.print("Enter Student ID to search: ");

            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid ID! Please enter a valid integer.");
                scanner.nextLine();
                return;
            }

            int studentId = scanner.nextInt();
            scanner.nextLine();

            // Search for the student
            Student student = service.searchStudentById(studentId);

            if (student != null) {
                System.out.println("\n✅ Student Found!");
                System.out.println("=".repeat(50));
                System.out.println(student.toString());
                System.out.println("=".repeat(50));
            } else {
                System.out.println("\n❌ Student with ID " + studentId + " not found!");
            }
        } catch (Exception e) {
            System.out.println("❌ Error while searching: " + e.getMessage());
        }
        System.out.println();
    }

    // ==================== OPERATION 4: UPDATE STUDENT ====================

    /**
     * Update an existing student's details
     */
    private static void updateStudent() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("✏️  UPDATE STUDENT DETAILS");
        System.out.println("=".repeat(50));

        try {
            System.out.print("Enter Student ID to update: ");

            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid ID! Please enter a valid integer.");
                scanner.nextLine();
                return;
            }

            int studentId = scanner.nextInt();
            scanner.nextLine();

            // Check if student exists
            Student existing = service.searchStudentById(studentId);
            if (existing == null) {
                System.out.println("❌ Student with ID " + studentId + " not found!");
                return;
            }

            System.out.println("\nCurrent Details: " + existing.toString());
            System.out.println("\n(Leave field empty to skip update)\n");

            // Input new name (optional)
            System.out.print("Enter new name (or press Enter to skip): ");
            String newName = scanner.nextLine().trim();

            // Input new age (optional)
            int newAge = 0;
            System.out.print("Enter new age (or press Enter to skip): ");
            String ageInput = scanner.nextLine().trim();
            if (!ageInput.isEmpty()) {
                try {
                    newAge = Integer.parseInt(ageInput);
                    if (newAge < 15 || newAge > 100) {
                        System.out.println("❌ Age must be between 15 and 100!");
                        return;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid age format!");
                    return;
                }
            }

            // Input new department (optional)
            System.out.print("Enter new department (or press Enter to skip): ");
            String newDepartment = scanner.nextLine().trim();

            // Input new marks (optional)
            double newMarks = -1;
            System.out.print("Enter new marks (or press Enter to skip): ");
            String marksInput = scanner.nextLine().trim();
            if (!marksInput.isEmpty()) {
                try {
                    newMarks = Double.parseDouble(marksInput);
                    if (newMarks < 0 || newMarks > 100) {
                        System.out.println("❌ Marks must be between 0 and 100!");
                        return;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid marks format!");
                    return;
                }
            }

            // Call update method
            service.updateStudent(studentId, newName, newAge, newDepartment, newMarks);

        } catch (Exception e) {
            System.out.println("❌ Error while updating: " + e.getMessage());
        }
        System.out.println();
    }

    // ==================== OPERATION 5: DELETE STUDENT ====================

    /**
     * Delete a student from the system
     */
    private static void deleteStudent() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🗑️  DELETE STUDENT RECORD");
        System.out.println("=".repeat(50));

        try {
            System.out.print("Enter Student ID to delete: ");

            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid ID! Please enter a valid integer.");
                scanner.nextLine();
                return;
            }

            int studentId = scanner.nextInt();
            scanner.nextLine();

            // Confirmation before deletion
            System.out.print("\n⚠️  Are you sure you want to delete this student? (yes/no): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();

            if (confirmation.equals("yes") || confirmation.equals("y")) {
                service.deleteStudent(studentId);
            } else {
                System.out.println("❌ Deletion cancelled!");
            }

        } catch (Exception e) {
            System.out.println("❌ Error while deleting: " + e.getMessage());
        }
        System.out.println();
    }

    // ==================== OPERATION 6: SORT BY NAME ====================

    /**
     * Sort students by name in alphabetical order
     */
    private static void sortByName() {
        try {
            service.sortByName();
        } catch (Exception e) {
            System.out.println("❌ Error while sorting: " + e.getMessage());
        }
        System.out.println();
    }

    // ==================== OPERATION 7: SORT BY MARKS ====================

    /**
     * Sort students by marks in descending order
     */
    private static void sortByMarks() {
        try {
            service.sortByMarks();
        } catch (Exception e) {
            System.out.println("❌ Error while sorting: " + e.getMessage());
        }
        System.out.println();
    }
}
