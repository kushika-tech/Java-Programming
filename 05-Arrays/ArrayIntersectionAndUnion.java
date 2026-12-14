import java.util.*;
public class ArrayIntersectionAndUnion {
    public static void main(String[] args) {
        Integer[] a = {1, 2, 3, 4}, b = {3, 4, 5, 6};
        Set<Integer> union = new TreeSet<>(Arrays.asList(a));
        union.addAll(Arrays.asList(b));
        Set<Integer> inter = new TreeSet<>(Arrays.asList(a));
        inter.retainAll(Arrays.asList(b));
        System.out.println("Union: " + union + ", Intersection: " + inter);
    }
}
