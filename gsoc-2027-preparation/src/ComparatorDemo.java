
import java.util.ArrayList;
import java.util.Comparator;

public class ComparatorDemo {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 8.2));
        students.add(new Student("Priya", 9.5));
        students.add(new Student("Amit", 7.8));
        students.add(new Student("Sneha", 9.1));

        // Sort by name
        students.sort(Comparator.comparing(s -> s.name));

        System.out.println("Sorted by name:");
        students.forEach(System.out::println);

        // Sort by CGPA in descending order
        students.sort(Comparator.comparingDouble(
                (Student s) -> s.cgpa
        ).reversed());

        System.out.println("\nSorted by CGPA (descending):");
        students.forEach(System.out::println);
    }
}
