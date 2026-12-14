import java.util.*;
public class HashSetUniqueWords {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>(List.of("apple", "banana", "apple", "cherry"));
        System.out.println("Unique set: " + set);
    }
}
