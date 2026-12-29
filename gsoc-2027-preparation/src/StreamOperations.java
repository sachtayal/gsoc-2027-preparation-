
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamOperations {

    public static void main(String[] args) {

        List<String> students = Arrays.asList(
                "rahul", "priya", "amit", "sneha"
        );

        // map(): Convert names to uppercase
        List<String> upperNames = students.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Uppercase names: " + upperNames);

        // filter() and collect(): Get names starting with A or P
        List<String> selected = students.stream()
                .filter(name -> name.startsWith("a") || name.startsWith("p"))
                .collect(Collectors.toList());

        System.out.println("Selected names: " + selected);

        // reduce(): Calculate total marks
        List<Integer> marks = Arrays.asList(80, 90, 75, 95);

        int total = marks.stream()
                .reduce(0, Integer::sum);

        System.out.println("Total marks: " + total);
    }
}
