
import java.util.ArrayList;
import java.util.List;

public class StreamDemo {

    public static void main(String[] args) {

        List<Integer> marks = new ArrayList<>();

        marks.add(65);
        marks.add(85);
        marks.add(92);
        marks.add(45);
        marks.add(78);
        marks.add(95);

        System.out.println("All marks:");
        marks.forEach(System.out::println);

        System.out.println("\nMarks greater than 80:");

        marks.stream()
                .filter(mark -> mark > 80)
                .forEach(System.out::println);

        System.out.println("\nSorted marks:");

        marks.stream()
                .sorted()
                .forEach(System.out::println);
    }
}
