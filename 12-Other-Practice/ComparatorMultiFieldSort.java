import java.util.*;
public class ComparatorMultiFieldSort {
    record Emp(String name, int age) {}
    public static void main(String[] args) {
        List<Emp> list = new ArrayList<>(List.of(new Emp("Sam", 30), new Emp("Sam", 24), new Emp("Amy", 28)));
        list.sort(Comparator.comparing(Emp::name).thenComparingInt(Emp::age));
        System.out.println(list);
    }
}
