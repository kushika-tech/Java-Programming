import java.util.*;
public class ContactBookCLI {
    public static void main(String[] args) {
        Map<String, String> contacts = new TreeMap<>();
        contacts.put("Alice", "9876543210");
        contacts.put("Bob", "9123456780");
        System.out.println("Contacts: " + contacts);
    }
}
