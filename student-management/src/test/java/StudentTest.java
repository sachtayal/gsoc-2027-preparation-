
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void studentShouldPassWhenMarksAreAbove40() {
        Student student = new Student(101, "Rahul", 75);
        assertTrue(student.hasPassed());
    }

    @Test
    void studentShouldFailWhenMarksAreBelow40() {
        Student student = new Student(102, "Amit", 30);
        assertFalse(student.hasPassed());
    }

    @Test
    void studentShouldPassWhenMarksAreExactly40() {
        Student student = new Student(103, "Priya", 40);
        assertTrue(student.hasPassed());
    }

    @Test
    void shouldRejectNegativeMarks() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(104, "Rahul", -5));
    }

    @Test
    void shouldRejectMarksAbove100() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(105, "Priya", 110));
    }

    @Test
    void shouldRejectEmptyStudentName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(106, "", 80));
    }

    @Test
    void shouldRejectInvalidStudentId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(0, "Amit", 80));
    }
}
