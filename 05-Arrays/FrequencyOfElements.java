import java.util.*;
public class FrequencyOfElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 4, 2};
        Map<Integer, Integer> freq = new LinkedHashMap<>();
        for (int x : arr) freq.put(x, freq.getOrDefault(x, 0) + 1);
        System.out.println("Frequencies: " + freq);
    }
}
