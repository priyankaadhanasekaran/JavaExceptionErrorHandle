import java.util.*;

public class TreeMapExample {
    public static void main(String[] args) {
        TreeMap<Integer, String> employees = new TreeMap<>();
        employees.put(101, "Priya");
        employees.put(103, "Sindhu");
        employees.put(102, "Harsha");

        System.out.println("Employees in alphabetical order:");
        employees.values().stream()
                .sorted()
                .forEach(System.out::println);
    }
}
