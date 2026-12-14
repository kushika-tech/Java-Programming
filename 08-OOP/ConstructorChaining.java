public class ConstructorChaining {
    ConstructorChaining() { this("Default Item", 1); }
    ConstructorChaining(String item, int qty) { System.out.println("Item: " + item + ", Qty: " + qty); }
    public static void main(String[] args) { new ConstructorChaining(); }
}
