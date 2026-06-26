import java.util.*;

public class MapExample  {
    public static void main(String[] args) {
        // Declare and initialize a HashMap
        Map<String, Integer> studentGrades = new HashMap<>();

        // Add key-value pairs to the map
        studentGrades.put("Alice", 95);
        studentGrades.put("Bob", 88);
        studentGrades.put("Charlie", 92);

        // Retrieve a value using its key
        int aliceGrade = studentGrades.get("Alice");
        System.out.println("Alice's grade: " + aliceGrade);

        // Check if a key exists
        boolean containsBob = studentGrades.containsKey("Bob");
        System.out.println("Contains Bob: " + containsBob);

        // Iterate through the map's entries
        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Remove an entry
        studentGrades.remove("Charlie");
        System.out.println("Map after removing Charlie: " + studentGrades);
    }
}