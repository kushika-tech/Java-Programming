import java.util.*;
public class HospitalPatientQueue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>(List.of("Patient-1", "Patient-2", "Patient-3"));
        System.out.println("Now consulting: " + queue.poll() + " | Waiting: " + queue);
    }
}
