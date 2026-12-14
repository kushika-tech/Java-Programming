import java.util.*;
public class ExpenseTracker {
    public static void main(String[] args) {
        Map<String, Double> expenses = Map.of("Food", 1200.0, "Travel", 850.0, "Books", 600.0);
        double total = expenses.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.println("Total Expenses: Rs. " + total);
    }
}
