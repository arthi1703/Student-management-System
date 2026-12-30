# Student Management System (Java CLI)

A console application to add, view, search, update and delete student records, saved in `students.csv`.

## How to run (needs JDK 8 or later)
Open a terminal in this folder.

    javac -d out src/com/sms/*.java src/com/sms/model/*.java src/com/sms/service/*.java src/com/sms/storage/*.java src/com/sms/exception/*.java src/com/sms/util/*.java
    java -cp out com.sms.Main

In Eclipse or IntelliJ: open the folder, mark `src` as the source folder, run `Main`.

## Features
- Add, view, update, delete students
- Search by ID or name
- Sort by ID, name or marks
- Automatic grade, course-wise count
- Input validation and permanent file storage

## Structure
| Package | Purpose |
|---|---|
| model | `Person`, `Student` |
| service | `StudentService` (business logic) |
| storage | `StudentStorage` interface and CSV implementation |
| exception | Custom exceptions |
| util | `InputReader` (validation) |

## Flow
Main (menu) -> StudentService (logic) -> StudentStorage (file)

## OOP and Java concepts used
- **Encapsulation:** private fields with getters and setters
- **Inheritance:** `Student extends Person`
- **Abstraction:** abstract class `Person`, interface `StudentStorage`
- **Polymorphism:** overridden `getRole()` and `toString()`; service works with any `StudentStorage`
- **Collections:** `LinkedHashMap`, `ArrayList`, `TreeMap`, `Comparator`
- **File handling:** `BufferedReader`, `BufferedWriter`, try-with-resources
- **Exception handling:** custom checked exceptions

## Limitations and future scope
Single user; commas are not allowed in text fields. Possible additions: MySQL with JDBC, login, GUI.
