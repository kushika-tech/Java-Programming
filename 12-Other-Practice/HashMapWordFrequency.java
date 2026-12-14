import java.util.*;
public class HashMapWordFrequency {
    public static void main(String[] args) {
        String[] words = "to be or not to be".split(" ");
        Map<String, Integer> map = new HashMap<>();
        for (String w : words) map.put(w, map.getOrDefault(w, 0) + 1);
        System.out.println(map);
    }
}
