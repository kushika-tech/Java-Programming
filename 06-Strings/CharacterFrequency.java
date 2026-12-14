import java.util.*;
public class CharacterFrequency {
    public static void main(String[] args) {
        String s = "programming";
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : s.toCharArray()) map.put(c, map.getOrDefault(c, 0) + 1);
        System.out.println(map);
    }
}
