import java.util.*;
public class DuplicateWord {
    public static void main(String[] args) {
        String text = "java is fun and java is powerful";
        String[] words = text.toLowerCase().split("\\s+");
        Set<String> seen = new HashSet<>(), dups = new LinkedHashSet<>();
        for (String w : words) if (!seen.add(w)) dups.add(w);
        System.out.println("Duplicate words: " + dups);
    }
}
