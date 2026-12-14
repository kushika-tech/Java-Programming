public class Product {
    int id; String name; double price;
    Product(int id, String name, double price) { this.id = id; this.name = name; this.price = price; }
    public String toString() { return "Product#" + id + ": " + name + " ($" + price + ")"; }
    public static void main(String[] args) {
        System.out.println(new Product(101, "Mechanical Keyboard", 79.99));
    }
}
