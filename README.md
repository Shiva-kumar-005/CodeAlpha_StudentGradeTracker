# CodeAlpha Student Grade Tracker

## 📌 Project Overview

The **Student Grade Tracker** is a Java console-based application developed as part of the **CodeAlpha Java Programming Internship**.

The application allows users to add students along with their subject marks and generate a student grade report. It calculates the average, highest mark, lowest mark, and grade for each student.

## 🎯 Features

- Add student details
- Enter marks for multiple subjects
- Store multiple students using `ArrayList`
- Calculate average marks
- Find highest marks
- Find lowest marks
- Calculate student grade
- Display a complete student report
- Simple menu-driven console interface

## 🛠️ Technologies Used

- **Java**
- **Object-Oriented Programming (OOP)**
- **ArrayList**
- **Scanner**
- **VS Code**

## 📂 Project Structure

```text
CodeAlpha_StudentGradeTracker/
│
├── StudentGradeTracker.java
└── README.md
```

## ▶️ How to Run

### 1. Compile the program

Open the terminal inside the project folder and run:

```bash
javac StudentGradeTracker.java
```

### 2. Run the program

```bash
java StudentGradeTracker
```

## 💻 Sample Output

```text
==============================
     STUDENT GRADE TRACKER
==============================
1. Add Student
2. View Students
3. Exit
Enter choice: 1

Enter student name: Shiva
Enter number of subjects: 3
Enter marks for subject 1: 90
Enter marks for subject 2: 99
Enter marks for subject 3: 80

Student added successfully!

==============================
     STUDENT GRADE TRACKER
==============================
1. Add Student
2. View Students
3. Exit
Enter choice: 2

===== STUDENT REPORT =====

----------------------------
Student Name : Shiva
Marks        : [90, 99, 80]
Average      : 89.67
Highest      : 99
Lowest       : 80
Grade        : A
```

## 📊 Grade Calculation

| Average Marks | Grade |
|---|---|
| 90 - 100 | A+ |
| 80 - 89 | A |
| 70 - 79 | B |
| 60 - 69 | C |
| 50 - 59 | D |
| Below 50 | F |

## 🧠 Concepts Demonstrated

This project demonstrates the following Java concepts:

- Classes and Objects
- Constructors
- Methods
- `ArrayList`
- `Scanner`
- Loops
- Conditional statements
- Encapsulation of student operations
- Basic exception-free input handling
- Menu-driven programming

## 🔮 Future Enhancements

The project can be further improved by adding:

- File storage for student records
- Student ID or roll number
- Subject names
- Update and delete student records
- Search students
- GUI using Java Swing or JavaFX
- Database connectivity using MySQL

## 👨‍💻 Author

**Shiva Kumar Talikoti**

Java Programming Internship  
**CodeAlpha**

## 📄 Internship Task

**Task 1 — Student Grade Tracker**

Developed as part of the CodeAlpha Java Programming Internship.