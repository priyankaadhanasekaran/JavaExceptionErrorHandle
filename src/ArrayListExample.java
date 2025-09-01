import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");

        System.out.println("ArrayList before removing: " + list);

        list.clear(); // Removes all elements

        System.out.println("ArrayList after removing: " + list);
    }
}
