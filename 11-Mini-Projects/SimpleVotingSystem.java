import java.util.*;
public class SimpleVotingSystem {
    public static void main(String[] args) {
        Map<String, Integer> votes = new HashMap<>(Map.of("Candidate A", 12, "Candidate B", 15));
        System.out.println("Election Tally: " + votes);
    }
}
