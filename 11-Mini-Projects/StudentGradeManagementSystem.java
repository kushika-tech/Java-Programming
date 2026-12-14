import java.util.*;
public class StudentGradeManagementSystem {
    public static void main(String[] args) {
        Map<String, Integer> grades = Map.of("Aarav", 88, "Diya", 95, "Kabir", 76);
        String topper = Collections.max(grades.entrySet(), Map.Entry.comparingByValue()).getKey();
        System.out.println("Topper: " + topper + " (" + grades.get(topper) + ")");
    }
}
