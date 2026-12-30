package com.sms;

import com.sms.exception.*;
import com.sms.model.Student;
import com.sms.service.StudentService;
import com.sms.storage.FileStudentStorage;
import com.sms.util.InputReader;
import java.io.IOException;
import java.util.*;

public class Main {
    private final InputReader in = new InputReader();
    private final StudentService service;

    private Main(StudentService service) { this.service = service; }

    public static void main(String[] args) {
        try {
            new Main(new StudentService(new FileStudentStorage("students.csv"))).run();
        } catch (IOException e) {
            System.out.println("Could not read the data file: " + e);
        }
    }

    private void run() {
        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by name");
            System.out.println("5. Update student");
            System.out.println("6. Delete student");
            System.out.println("7. Course-wise count");
            System.out.println("0. Exit");
            int choice = in.integer("Choose: ", 0, 7);
            try {
                switch (choice) {
                    case 1: add(); break;
                    case 2: viewAll(); break;
                    case 3: print(Collections.singletonList(service.find(askId()))); break;
                    case 4: print(service.searchByName(in.text("Name contains: "))); break;
                    case 5: update(); break;
                    case 6: delete(); break;
                    case 7: courseCount(); break;
                    default:
                        System.out.println("Goodbye!");
                        return;
                }
            } catch (StudentNotFoundException | DuplicateStudentException e) {
                System.out.println(e.getMessage());
            } catch (IOException e) {
                System.out.println("Could not save, no changes made: " + e);
            }
        }
    }

    private int askId() { return in.integer("Student ID: ", 1, 999999); }

    private void add() throws DuplicateStudentException, IOException {
        int id = askId();
        if (service.exists(id)) throw new DuplicateStudentException(id);
        service.add(new Student(id,
                in.text("Name: "),
                in.integer("Age: ", 15, 100),
                in.email("Email: "),
                in.text("Course: "),
                in.decimal("Marks (0-100): ", 0, 100)));
        System.out.println("Student added.");
    }

    private void viewAll() {
        System.out.println("Sort by: 1. ID  2. Name  3. Marks (high to low)");
        int choice = in.integer("Choose: ", 1, 3);
        Comparator<Student> order = Comparator.comparingInt(Student::getId);
        if (choice == 2) order = Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER);
        if (choice == 3) order = Comparator.comparingDouble(Student::getMarks).reversed();
        print(service.getAll(order));
    }

    private void update() throws StudentNotFoundException, IOException {
        Student s = new Student(service.find(askId()));
        System.out.println("1. Name  2. Age  3. Email  4. Course  5. Marks");
        switch (in.integer("Field to update: ", 1, 5)) {
            case 1: s.setName(in.text("New name: ")); break;
            case 2: s.setAge(in.integer("New age: ", 15, 100)); break;
            case 3: s.setEmail(in.email("New email: ")); break;
            case 4: s.setCourse(in.text("New course: ")); break;
            default: s.setMarks(in.decimal("New marks: ", 0, 100));
        }
        service.update(s);
        System.out.println("Student updated.");
    }

    private void delete() throws StudentNotFoundException, IOException {
        Student s = service.find(askId());
        print(Collections.singletonList(s));
        if (in.line("Delete this student? (y/n): ").equalsIgnoreCase("y")) {
            service.delete(s.getId());
            System.out.println("Student deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private void courseCount() {
        Map<String, Integer> counts = service.countByCourse();
        if (counts.isEmpty()) System.out.println("No records.");
        counts.forEach((course, n) -> System.out.println(course + ": " + n));
    }

    private void print(List<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.printf("%n%-6s %-20s %-4s %-28s %-12s %6s  %s%n",
                "ID", "Name", "Age", "Email", "Course", "Marks", "Grade");
        list.forEach(System.out::println);
        System.out.println("Total: " + list.size());
    }
}
