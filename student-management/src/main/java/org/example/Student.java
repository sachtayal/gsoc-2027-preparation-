
package org.example;

public class Student {

    private int id;
    private String name;
    private int marks;

    public Student(int id, String name, int marks) {

        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        this.marks = marks;
    }
    public boolean hasPassed() {
        return marks >= 40;
    }
}
