import java.util.*;
public class TreeMapSortedDirectory {
    public static void main(String[] args) {
        Map<String, Integer> dir = new TreeMap<>(Map.of("Zara", 103, "Aman", 101, "Neha", 102));
        System.out.println("Sorted Directory: " + dir);
    }
}
