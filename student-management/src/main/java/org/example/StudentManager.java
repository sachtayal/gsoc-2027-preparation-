
package org.example;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private final List<Student> students = new ArrayList<>();

    public boolean addStudent(Student student) {
        if (findStudentById(student.getId()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean updateMarks(int id, int newMarks) {
        if (newMarks < 0 || newMarks > 100) {
            return false;
        }

        Student student = findStudentById(id);

        if (student == null) {
            return false;
        }

        student.setMarks(newMarks);
        return true;
    }

    public boolean removeStudent(int id) {
        return students.removeIf(student -> student.getId() == id);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public int getStudentCount() {
        return students.size();
    }
}
