import java.util.*;
public class LambdaFilterAndSort {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Kiran", "Anil", "Meera", "Ajay"));
        names.removeIf(n -> !n.startsWith("A"));
        names.sort(String::compareTo);
        System.out.println(names);
    }
}
