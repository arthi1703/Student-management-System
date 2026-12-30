package com.sms.model;

/** A student IS-A Person (Inheritance). */
public class Student extends Person {
    private final int id;      // unique, cannot change
    private String course;
    private double marks;

    public Student(int id, String name, int age, String email, String course, double marks) {
        super(name, age, email);
        this.id = id;
        this.course = course;
        this.marks = marks;
    }

    /** Copy constructor, used to edit safely before saving. */
    public Student(Student other) {
        this(other.id, other.getName(), other.getAge(), other.getEmail(), other.course, other.marks);
    }

    public int getId()        { return id; }
    public String getCourse() { return course; }
    public double getMarks()  { return marks; }

    public void setCourse(String course) { this.course = course; }
    public void setMarks(double marks)   { this.marks = marks; }

    public String getGrade() {
        if (marks >= 90) return "O";
        if (marks >= 80) return "A+";
        if (marks >= 70) return "A";
        if (marks >= 60) return "B";
        if (marks >= 50) return "C";
        return "F";
    }

    @Override
    public String getRole() { return "Student"; }   // Polymorphism

    @Override
    public String toString() {
        return String.format("%-6d %-20s %-4d %-28s %-12s %6.2f  %s",
                id, getName(), getAge(), getEmail(), course, marks, getGrade());
    }
}
