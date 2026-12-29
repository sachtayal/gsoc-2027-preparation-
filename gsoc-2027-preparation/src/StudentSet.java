
import java.util.HashSet;

public class StudentSet {
    public static void main(String[] args) {

        HashSet<String> students = new HashSet<>();

        students.add("Rahul");
        students.add("Amit");
        students.add("Priya");
        students.add("Sneha");
        students.add("Rahul");

        System.out.println("Students: " + students);

        System.out.println("Total unique students: " + students.size());

        System.out.println("Contains Priya: " + students.contains("Priya"));

        students.remove("Amit");

        System.out.println("After removal: " + students);
    }
}
