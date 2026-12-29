
class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class GenericDemo {
    public static void main(String[] args) {

        Box<String> nameBox = new Box<>();
        nameBox.setValue("Sach Tayal");

        Box<Integer> marksBox = new Box<>();
        marksBox.setValue(95);

        System.out.println("Name: " + nameBox.getValue());
        System.out.println("Marks: " + marksBox.getValue());
    }
}
