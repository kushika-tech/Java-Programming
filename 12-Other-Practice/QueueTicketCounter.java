import java.util.*;
public class QueueTicketCounter {
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>(List.of(101, 102, 103));
        System.out.println("Serving token: " + q.poll());
    }
}
