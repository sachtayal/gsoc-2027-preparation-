
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentManagerTest {

    @Test
    void shouldAddStudent() {
        StudentManager manager = new StudentManager();

        boolean added = manager.addStudent(
                new Student(101, "Rahul", 75));

        assertTrue(added);
        assertEquals(1, manager.getStudentCount());
    }

    @Test
    void shouldPreventDuplicateStudentIds() {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(101, "Rahul", 75));

        boolean added = manager.addStudent(
                new Student(101, "Priya", 90));

        assertFalse(added);
        assertEquals(1, manager.getStudentCount());
    }

    @Test
    void shouldFindStudentById() {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(102, "Priya", 90));

        Student result = manager.findStudentById(102);

        assertNotNull(result);
        assertEquals("Priya", result.getName());
    }

    @Test
    void shouldRemoveStudentById() {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(103, "Amit", 60));

        assertTrue(manager.removeStudent(103));
        assertEquals(0, manager.getStudentCount());
    }

    @Test
    void shouldUpdateStudentMarks() {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(101, "Rahul", 60));

        assertTrue(manager.updateMarks(101, 95));
        assertEquals(95, manager.findStudentById(101).getMarks());
    }

    @Test
    void shouldReturnFalseWhenUpdatingMissingStudent() {
        StudentManager manager = new StudentManager();

        assertFalse(manager.updateMarks(999, 80));
    }

    @Test
    void shouldRejectMarksAbove100DuringUpdate() {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(101, "Rahul", 60));

        boolean updated = manager.updateMarks(101, 120);

        assertFalse(updated);
        assertEquals(60, manager.findStudentById(101).getMarks());
    }

    @Test
    void shouldRejectNegativeMarksDuringUpdate() {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(102, "Priya", 80));

        boolean updated = manager.updateMarks(102, -10);

        assertFalse(updated);
        assertEquals(80, manager.findStudentById(102).getMarks());
    }

}
