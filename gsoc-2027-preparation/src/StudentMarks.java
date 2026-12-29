
import java.util.HashMap;

public class StudentMarks {
    public static void main(String[] args) {

        HashMap<String, Integer> marks = new HashMap<>();

        marks.put("Rahul", 85);
        marks.put("Amit", 92);
        marks.put("Priya", 95);
        marks.put("Sneha", 88);

        System.out.println("Priya's marks: " + marks.get("Priya"));

        marks.put("Rahul", 90);

        System.out.println("Updated Rahul's marks: " + marks.get("Rahul"));

        System.out.println("All student marks: " + marks);
        System.out.println("Number of students: " + marks.size());
    }
}
