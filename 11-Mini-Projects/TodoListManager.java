import java.util.*;
public class TodoListManager {
    public static void main(String[] args) {
        List<String> todos = new ArrayList<>(List.of("Push code to GitHub", "Practice Java OOP"));
        todos.remove(0);
        System.out.println("Pending Tasks: " + todos);
    }
}
