# 🚀 Quick Start Guide - Student Management System

**Get your project running in less than 5 minutes!**

---

## ⚡ Method 1: Using Maven (Recommended)

### Step 1️⃣: Open Terminal in VS Code
```bash
Ctrl + ` (backtick)
```

### Step 2️⃣: Navigate to Project
```bash
cd c:\Users\91953\Desktop\student_management
```

### Step 3️⃣: Compile the Project
```bash
mvn clean compile
```

### Step 4️⃣: Run the Application
```bash
mvn exec:java -Dexec.mainClass="com.studentmgmt.Main"
```

**✅ You should see the menu!**

---

## ⚡ Method 2: Using VS Code Run Button (Easiest)

### Step 1️⃣: Open Main.java
Navigate to: `src/main/java/com/studentmgmt/Main.java`

### Step 2️⃣: Click Run
- Look for the **"Run"** button (▶ icon) at the top-right corner
- Click it

### Step 3️⃣: Select Runtime
- Choose **"Run"** option when prompted

**✅ Application starts automatically!**

---

## ⚡ Method 3: Direct Java Compilation

### Step 1️⃣: Create output directory
```bash
mkdir bin
```

### Step 2️⃣: Compile all Java files
```bash
javac -d bin src/main/java/com/studentmgmt/*.java
```

### Step 3️⃣: Run the application
```bash
java -cp bin com.studentmgmt.Main
```

**✅ Program runs directly!**

---

## 🧪 Test the Application

Once running, try these:

### ✅ Test 1: Add a Student
```
Choice: 1
ID: 101
Name: Raj Kumar
Age: 20
Department: CSE
Marks: 95
```

### ✅ Test 2: Add Another Student
```
Choice: 1
ID: 102
Name: Priya Sharma
Age: 19
Department: ECE
Marks: 88
```

### ✅ Test 3: View All Students
```
Choice: 2
See all students displayed!
```

### ✅ Test 4: Search Student
```
Choice: 3
ID: 101
See: Raj Kumar's details
```

### ✅ Test 5: Sort by Name
```
Choice: 6
See: Students sorted A-Z
```

### ✅ Test 6: Sort by Marks
```
Choice: 7
See: Students sorted by marks (highest first)
```

### ✅ Test 7: Update Student
```
Choice: 4
ID: 101
Update marks to: 98
```

### ✅ Test 8: Delete Student
```
Choice: 5
ID: 102
Confirm: yes
Student deleted!
```

### ✅ Test 9: Exit
```
Choice: 8
Program exits gracefully
```

---

## 🔧 Troubleshooting

| Issue | Solution |
|-------|----------|
| `Command 'java' not found` | Install JDK 17 from java.oracle.com |
| `Command 'mvn' not found` | Install Maven from maven.apache.org |
| Cannot find symbol errors | Make sure all files are in correct package |
| Scanner issues | Try Method 2 (VS Code Run button) |
| Port conflict | Terminal is already using port, restart VS Code |

---

## 📋 System Requirements Checklist

- [ ] JDK 17 installed? → `java -version`
- [ ] Maven installed? → `mvn -version`
- [ ] VS Code with Java Extension Pack? ✅
- [ ] Project opened in VS Code? ✅
- [ ] Can see all Java files? ✅

---

## 💡 Pro Tips

1. **Save your data externally**: Current data is lost when you exit (no database)
2. **Try all menu options**: Test all 8 functions
3. **Test edge cases**: Try invalid inputs (age > 100, marks > 100, etc.)
4. **For errors**: Read the error messages carefully - they guide you!

---

## 📁 File Locations

| File | Purpose |
|------|---------|
| [src/main/java/com/studentmgmt/Student.java](../src/main/java/com/studentmgmt/Student.java) | Model class |
| [src/main/java/com/studentmgmt/StudentService.java](../src/main/java/com/studentmgmt/StudentService.java) | Business logic |
| [src/main/java/com/studentmgmt/Main.java](../src/main/java/com/studentmgmt/Main.java) | Main program |
| [pom.xml](../pom.xml) | Maven configuration |
| [README.md](../README.md) | Full documentation |
| [VIVA_EXPLANATION.md](../VIVA_EXPLANATION.md) | Viva Q&A |

---

## 🎓 Next Steps

1. ✅ **Run the application** (methods above)
2. ✅ **Test all features** (use test cases above)
3. ✅ **Read code comments** (understand each section)
4. ✅ **Study VIVA_EXPLANATION.md** (prepare for viva)
5. ✅ **Modify and enhance** (add features as needed)

---

## 🤔 Have Questions?

- Check [README.md](../README.md) for complete documentation
- Check [VIVA_EXPLANATION.md](../VIVA_EXPLANATION.md) for detailed Q&A
- Read code comments for explanations
- Refer to Java documentation: https://docs.oracle.com/javase/17/

---

## ✨ You're Ready!

Your Student Management System is production-ready. All validations, error handling, and OOP principles are implemented. Just run it and enjoy! 🎉

**Happy Coding!** 💻
