
package org.example;

public class Main {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        // Add students
        manager.addStudent(new Student(101, "Rahul", 75));
        manager.addStudent(new Student(102, "Priya", 92));
        manager.addStudent(new Student(103, "Amit", 35));

        // Display all students
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("\nAll Students:");

        for (Student student : manager.getAllStudents()) {
            System.out.println(
                    "ID: " + student.getId()
                            + ", Name: " + student.getName()
                            + ", Marks: " + student.getMarks()
            );
        }

        // Search by ID
        System.out.println("\nSearching for student ID 102:");

        Student result = manager.findStudentById(102);

        if (result != null) {
            System.out.println("Found: " + result.getName());
        } else {
            System.out.println("Student not found.");
        }

        // Update marks
        manager.updateMarks(101, 95);

        System.out.println("\nUpdated Rahul's marks: "
                + manager.findStudentById(101).getMarks());

        // Total students
        System.out.println("\nTotal Students: " + manager.getStudentCount());
    }
}
