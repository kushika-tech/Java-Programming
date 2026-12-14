import java.util.*;
public class StackUndoRedo {
    public static void main(String[] args) {
        Deque<String> history = new ArrayDeque<>();
        history.push("Typed 'Hello'"); history.push("Typed ' World'");
        System.out.println("Undo: " + history.pop());
    }
}
