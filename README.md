
# 🎓 Student Management System

A Java-based Student Management System that provides an efficient way to manage student records through a simple command-line interface (CLI). The application supports adding, viewing, searching, updating, deleting, and sorting student information, with data stored persistently in a CSV file.

## ✨ Features

- ➕ **Add Students** – Add new student records.
- 📋 **View Students** – Display all registered student records.
- 🔍 **Search Students** – Search students by ID or name.
- ✏️ **Update Records** – Modify existing student information.
- 🗑️ **Delete Students** – Remove student records.
- 🔃 **Sort Students** – Sort records by ID, name, or marks.
- 🎯 **Automatic Grade Calculation** – Calculate grades based on student marks.
- 📊 **Course-wise Student Count** – View the number of students enrolled in each course.
- ✅ **Input Validation** – Validate user inputs and handle invalid data.
- 💾 **Persistent Storage** – Store and retrieve student records using CSV files.

## 🛠️ Technologies Used

- **Java** – Core application development.
- **OOP Concepts** – Encapsulation, Inheritance, Abstraction, and Polymorphism.
- **Java Collections Framework** – Managing and sorting student records.
- **File Handling** – Reading and writing student data.
- **CSV** – Persistent data storage.
- **Exception Handling** – Handling runtime and input errors.

## ⚙️ Installation & Setup

### Prerequisites

- Java Development Kit (JDK 8 or later)
- Java IDE (IntelliJ IDEA, Eclipse, or VS Code)
- Git (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/arthi1703/Student-management-System.git
```

### 2. Navigate to the Project Directory

```bash
cd Student-management-System
```

### 3. Compile and Run

Open the project in your preferred Java IDE and run the `Main.java` file.

## 🏗️ Application Architecture

The project follows a layered architecture to separate application responsibilities.

```text
        Main.java
           |
           ▼
    StudentService
           |
           ▼
    StudentStorage
           |
           ▼
      students.csv
```

- **Model Layer:** Represents student data and personal information.
- **Service Layer:** Handles student management operations and business logic.
- **Storage Layer:** Manages reading and writing student records.
- **Utility Layer:** Handles user input and validation.
- **Exception Layer:** Handles application-specific errors.

## 🧠 Core Java Concepts Implemented

- **Encapsulation:** Protecting data using private fields and getters/setters.
- **Inheritance:** Reusing properties and methods through inheritance.
- **Abstraction:** Hiding implementation details using abstract classes and interfaces.
- **Polymorphism:** Supporting flexible object behavior.
- **Collections:** Using Java collections to manage student records.
- **File Handling:** Reading and writing student data using CSV files.
- **Exception Handling:** Managing errors and invalid inputs.
- **Try-with-resources:** Managing file resources efficiently.

## 💾 Data Storage

Student information is stored in a `students.csv` file.

The application uses CSV-based file storage to maintain student records even after the program is closed.

## 🚀 Future Enhancements

- [ ] Integrate MySQL database using JDBC.
- [ ] Implement user authentication and login.
- [ ] Develop a graphical user interface (GUI).
- [ ] Add attendance management.
- [ ] Generate student performance reports.
- [ ] Support multiple user roles (Admin and Student).

## ⚠️ Current Limitations

- The application currently supports single-user access.
- Text fields may not support commas in the current CSV format.
- Data is stored locally in CSV files rather than a database.


**Thank you for visiting the Student Management System repository!**
