# Student Management System - Advanced Java Assignment

A professional, console-based **Student Management System** built using **Java (JDK 17)** with **ArrayList** for data storage. This project follows Object-Oriented Programming principles and demonstrates advanced Java concepts.

---

## 📋 Project Overview

This is a complete menu-driven application that allows users to:
- ✅ Add new student records
- 👁️ View all students
- 🔍 Search student by ID
- ✏️ Update student details
- 🗑️ Delete student records
- 📊 Sort students by name (A-Z)
- 📈 Sort students by marks (Highest-Lowest)
- 🚪 Exit the program

---

## 🏗️ Project Structure

```
student_management/
│
├── pom.xml                                    # Maven configuration file
├── README.md                                  # This file
├── VIVA_EXPLANATION.md                        # Viva Q&A document
│
└── src/
    ├── main/
    │   └── java/
    │       └── com/studentmgmt/
    │           ├── Student.java               # Model class with attributes
    │           ├── StudentService.java        # Business logic & ArrayList operations
    │           └── Main.java                  # Menu-driven main program
    │
    └── test/
        └── java/                              # For future test cases
```

---

## 👥 Student Fields

| Field | Data Type | Constraints |
|-------|-----------|-------------|
| Student ID | `int` | Unique, positive integer |
| Name | `String` | Minimum 2 characters |
| Age | `int` | Between 15-100 |
| Department | `String` | Non-empty (CSE, ECE, ME, etc.) |
| Marks | `double` | Between 0-100 |

---

## 🎓 Class Descriptions

### 1. **Student.java** (Model Class)
- **Purpose**: Represents a student entity with encapsulation
- **Features**:
  - 5 private attributes
  - Constructor with all parameters
  - Getter and Setter methods for each field
  - Custom `toString()` method for formatted output
- **Concepts**: Encapsulation, Getter/Setter, toString() override

### 2. **StudentService.java** (Service/Business Logic)
- **Purpose**: Handles all ArrayList operations and business logic
- **Key Methods**:
  - `addStudent()` - Add with duplicate ID check
  - `displayAllStudents()` - Show all records
  - `searchStudentById()` - Find student by ID
  - `updateStudent()` - Update specific fields
  - `deleteStudent()` - Remove student record
  - `sortByName()` - Sort A-Z using Comparator
  - `sortByMarks()` - Sort by descending marks using Comparator
- **Concepts**: ArrayList, Comparator, Exception Handling

### 3. **Main.java** (Driver/Console Interface)
- **Purpose**: Menu-driven user interface
- **Features**:
  - Switch-case menu structure
  - Input validation with error handling
  - User-friendly console output
  - Scanner for input management
- **Concepts**: Scanner I/O, Switch-case, Try-catch, Input Validation

---

## 🔧 System Requirements

- **Java**: JDK 17 or newest stable version
- **Maven**: 3.6+
- **OS**: Windows, Linux, macOS
- **RAM**: 2GB minimum
- **Disk Space**: 500MB for project + dependencies

---

## 🚀 How to Run in VS Code

### **Step 1: Download and Install Java JDK 17**
```bash
# Verify installation
java -version
javac -version
```

### **Step 2: Install Maven**
```bash
# Verify Maven installation
mvn -version
```

### **Step 3: Open Project in VS Code**
```bash
cd c:\Users\91953\Desktop\student_management
code .
```

### **Step 4: Install Required VS Code Extensions**
1. **Extension Pack for Java** (Microsoft)
2. **Maven for Java** (Microsoft)

### **Step 5: Compile the Project**

**Option A: Using Maven in Terminal**
```bash
# Navigate to project directory
cd c:\Users\91953\Desktop\student_management

# Compile
mvn clean compile

# Run
mvn exec:java -Dexec.mainClass="com.studentmgmt.Main"
```

**Option B: Using VS Code**
1. Open `Main.java`
2. Click **"Run"** (play icon) at the top-right
3. Select **"Run"** option

**Option C: Direct Java Execution**
```bash
# Compile all files
javac -d bin src/main/java/com/studentmgmt/*.java

# Run the application
java -cp bin com.studentmgmt.Main
```

---

## 💻 Example Usage

```
✨ Welcome to Student Management System ✨

╔════════════════════════════════════════╗
║  🎓 STUDENT MANAGEMENT SYSTEM 🎓      ║
╠════════════════════════════════════════╣
║  1️⃣  Add Student                      ║
║  2️⃣  View All Students                ║
║  3️⃣  Search Student (by ID)           ║
║  4️⃣  Update Student Details           ║
║  5️⃣  Delete Student Record            ║
║  6️⃣  Sort Students by Name            ║
║  7️⃣  Sort Students by Marks           ║
║  8️⃣  Exit Program                     ║
╚════════════════════════════════════════╝

👉 Enter your choice (1-8): 1

==================================================
➕ ADD NEW STUDENT
==================================================
Enter Student ID: 101
Enter Student Name: Raj Kumar
Enter Age: 20
Enter Department: CSE
Enter Marks (0-100): 95
✅ Student added successfully!
```

---

## 🎯 Key Features & Advanced Concepts

### **1. ArrayList Implementation**
```java
private ArrayList<Student> students;
```
- Dynamic array for flexible student storage
- No fixed size limitations
- Easy add/remove operations

### **2. Comparator for Sorting**
```java
// Sort by Name (A-Z)
students.sort(Comparator.comparing(Student::getName));

// Sort by Marks (Highest-Lowest)
students.sort(Comparator.comparingDouble(Student::getMarks).reversed());
```

### **3. Exception Handling**
```java
try {
    // Code that might throw exception
} catch (Exception e) {
    System.out.println("❌ Error: " + e.getMessage());
}
```

### **4. Input Validation**
```java
if (!scanner.hasNextInt()) {
    System.out.println("❌ Invalid input!");
    scanner.nextLine(); // Clear buffer
    continue;
}
```

### **5. Encapsulation**
```java
private int studentId;  // Private fields

public int getStudentId() { }  // Public getters
public void setStudentId() { } // Public setters
```

---

## 🧪 Sample Test Cases

### **Test 1: Add Student**
```
Input: ID=101, Name=Raj Kumar, Age=20, Department=CSE, Marks=95
Expected: Student added successfully
```

### **Test 2: Search Student**
```
Input: Search ID=101
Expected: Display student details
```

### **Test 3: Duplicate ID Check**
```
Input: Add student with ID=101 (already exists)
Expected: Error message - "Student with ID 101 already exists!"
```

### **Test 4: Invalid Age**
```
Input: Age=14 or Age=101
Expected: Error message - "Age must be between 15 and 100!"
```

### **Test 5: Sort by Marks**
```
Input: Students with marks [85, 92, 78, 88]
Expected: Display sorted as [92, 88, 85, 78]
```

---

## 📊 Menu Flow Chart

```
START
  ↓
Display Menu
  ↓
User Choice?
  ├→ 1: Add Student → Validate → Add to ArrayList → Sort by ID → Save
  ├→ 2: View All → Display formatted list
  ├→ 3: Search → Find by ID → Display or Not Found
  ├→ 4: Update → Find → Update fields → Save
  ├→ 5: Delete → Find → Confirm → Delete → Save
  ├→ 6: Sort Name → Sort ArrayList → Display
  ├→ 7: Sort Marks → Sort ArrayList → Display
  └→ 8: Exit → Close Scanner → END
  ↓
Loop back to Menu
```

---

## 🔍 Code Quality Features

✅ **Proper Java Naming Conventions**
- Classes: PascalCase (`Student`, `StudentService`)
- Methods/Variables: camelCase (`addStudent`, `studentId`)
- Constants: UPPER_CASE (if any)

✅ **Comprehensive Comments**
- Class-level documentation with `@author`, `@version`
- Method documentation with `@param`, `@return`
- Section dividers for code organization

✅ **Error Handling**
- Try-catch blocks for exceptions
- Input validation at every step
- User-friendly error messages

✅ **Object-Oriented Design**
- Single Responsibility Principle
- Proper encapsulation
- Code reusability

---

## 📝 Viva Preparation

Refer to [VIVA_EXPLANATION.md](VIVA_EXPLANATION.md) for:
- Expected viva questions
- Detailed answers
- Code explanations
- Advanced Java concepts

---

## 🎓 Learning Outcomes

After completing this project, you'll understand:
- ✅ ArrayList vs Array
- ✅ Object-Oriented Programming principles
- ✅ Encapsulation and data hiding
- ✅ Comparator interface for sorting
- ✅ Exception handling and validation
- ✅ File Input/Output operations
- ✅ Scanner for console input
- ✅ Menu-driven application design
- ✅ Code organization and modularity

---

## 🐛 Troubleshooting

| Problem | Solution |
|---------|----------|
| Command not found: `java` | Install JDK, add to PATH |
| Command not found: `mvn` | Install Maven, add to PATH |
| Cannot find symbol errors | Ensure all Java files are in correct package |
| Scanner issues | Clear buffer with `scanner.nextLine()` after input |
| ArrayList errors | Ensure ArrayList is imported and initialized |

---

## 📞 Support

For issues or questions:
1. Check Java documentation: https://docs.oracle.com/javase/17/docs/
2. Maven guide: https://maven.apache.org/guides/
3. VS Code Java support: https://code.visualstudio.com/docs/languages/java

---

## ✨ Author Notes

This project is designed for:
- Advanced Java assignment submission
- Interview preparation
- Portfolio demonstration
- Learning OOP concepts

**Modification**: Feel free to add more fields, features, or implement database connectivity for advanced versions!

---

## 📄 License

Educational project - Free to use and modify for learning purposes.

---

**Last Updated**: March 2026  
**Status**: Production Ready ✅
