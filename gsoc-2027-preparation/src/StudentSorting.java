
import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {

    String name;
    double cgpa;

    Student(String name, double cgpa) {
        this.name = name;
        this.cgpa = cgpa;
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(this.cgpa, other.cgpa);
    }

    @Override
    public String toString() {
        return name + " - " + cgpa;
    }
}

public class StudentSorting {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 8.2));
        students.add(new Student("Priya", 9.5));
        students.add(new Student("Amit", 7.8));
        students.add(new Student("Sneha", 9.1));

        Collections.sort(students);

        System.out.println("Students sorted by CGPA:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}
