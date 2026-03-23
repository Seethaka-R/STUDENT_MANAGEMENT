package com.studentmgmt;

/**
 * Student Model Class
 * 
 * Represents a student entity with all required attributes.
 * Uses encapsulation with private fields and public getters/setters.
 * 
 * @author Advanced Java Assignment
 * @version 1.0
 */
public class Student {
    // Private fields to store student information
    private int studentId;
    private String name;
    private int age;
    private String department;
    private double marks;

    /**
     * Constructor to initialize a Student object with all parameters
     * 
     * @param studentId Unique identifier for the student
     * @param name      Name of the student
     * @param age       Age of the student
     * @param department Department of the student
     * @param marks     Academic marks of the student
     */
    public Student(int studentId, String name, int age, String department, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    // ==================== Getter Methods ====================

    /**
     * Get the student ID
     * @return studentId
     */
    public int getStudentId() {
        return studentId;
    }

    /**
     * Get the student name
     * @return name of the student
     */
    public String getName() {
        return name;
    }

    /**
     * Get the student age
     * @return age of the student
     */
    public int getAge() {
        return age;
    }

    /**
     * Get the student department
     * @return department of the student
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Get the student marks
     * @return marks of the student
     */
    public double getMarks() {
        return marks;
    }

    // ==================== Setter Methods ====================

    /**
     * Set the student ID
     * @param studentId new student ID
     */
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    /**
     * Set the student name
     * @param name new name of the student
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Set the student age
     * @param age new age of the student
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Set the student department
     * @param department new department of the student
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Set the student marks
     * @param marks new marks of the student
     */
    public void setMarks(double marks) {
        this.marks = marks;
    }

    // ==================== toString Method ====================

    /**
     * Returns a string representation of the Student object
     * Used for displaying student information in a formatted manner
     * 
     * @return Formatted string with all student details
     */
    @Override
    public String toString() {
        return String.format(
            "ID: %d | Name: %-20s | Age: %d | Department: %-15s | Marks: %.2f",
            studentId, name, age, department, marks
        );
    }
}
