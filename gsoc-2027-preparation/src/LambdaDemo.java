
import java.util.ArrayList;

public class LambdaDemo {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Priya");
        students.add("Amit");
        students.add("Sneha");

        // Traditional for loop
        System.out.println("Using traditional loop:");

        for (String student : students) {
            System.out.println(student);
        }

        // Lambda expression
        System.out.println("\nUsing lambda expression:");

        students.forEach(name -> System.out.println(name));
    }
}
