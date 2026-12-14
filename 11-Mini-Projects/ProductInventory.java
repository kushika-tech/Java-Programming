import java.util.*;
public class ProductInventory {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>(Map.of("Laptop", 10, "Mouse", 35));
        stock.put("Laptop", stock.get("Laptop") - 2);
        System.out.println("Inventory: " + stock);
    }
}
