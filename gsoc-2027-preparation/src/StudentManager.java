
import java.util.ArrayList;
import java.util.Collections;

public class StudentManager {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Amit");
        students.add("Priya");
        students.add("Sneha");
        students.add("Karan");

        students.remove("Rahul");

        Collections.sort(students);

        System.out.println("Students: " + students);
        System.out.println("Total students: " + students.size());
    }
}
