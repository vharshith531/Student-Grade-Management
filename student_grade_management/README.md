# Student Grade Management System

A straightforward Console-Based Java application that allows users to perform standard CRUD (Create, Read, Update, Delete) operations on student records via an interactive terminal menu. It also supports data persistence by saving student grades into a text file.

## Core Features

- **Add Student**: Add new students by entering their Student ID, Name, and Marks.
- **View Students**: View a list of all current students stored in the system memory.
- **Save to File**: Persistently save the current list of students to `student.txt` so the data is not lost when the program closes.
- **Exit**: Close the interactive console.

## Project Structure

```
student_grade_management/
├── src/
│   ├── Main.java          # The program entry point and interactive menu logic
│   ├── Student.java       # The data model representing a single student
│   ├── GradeManager.java  # Active system memory; holds the logic for storing/displaying students
│   └── FileHandler.java   # Data persistence handler; saves memory to the text file
├── student.txt            # The text file where all student data is saved (created post-execution)
└── README.md              # Project documentation
```

## Prerequisites

- **Java Development Kit (JDK)** installed on your machine.
- A terminal or command prompt window.

## How to Run

1. Open your terminal or Command Prompt.
2. Navigate to the `src` directory of the project:
   ```bash
   cd path\to\student_grade_management\src
   ```
3. Compile all the Java files inside the `src` directory:
   ```bash
   javac *.java
   ```
4. Run the main application:
   ```bash
   java Main
   ```
5. Follow the on-screen menu to interact with the program!

## How Saving Works

When you enter `3` from the main menu, the `FileHandler` takes the currently stored students inside the `GradeManager` memory banks and permanently writes them to `student.txt`.

If you close the application and check your `student_grade_management/student.txt` file, you will be able to read the formatted records directly.
