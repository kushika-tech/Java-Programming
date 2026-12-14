import java.util.*;
public class ArrayListCRUD {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Java", "Python", "C++"));
        list.set(2, "Go"); list.remove("Python");
        System.out.println(list);
    }
}
