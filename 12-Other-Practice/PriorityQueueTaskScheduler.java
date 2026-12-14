import java.util.*;
public class PriorityQueueTaskScheduler {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(List.of(3, 1, 2));
        while (!pq.isEmpty()) System.out.println("Processing priority: " + pq.poll());
    }
}
