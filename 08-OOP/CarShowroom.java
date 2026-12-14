public class CarShowroom {
    String model; int year; double price;
    CarShowroom(String model, int year, double price) { this.model = model; this.year = year; this.price = price; }
    void display() { System.out.println(year + " " + model + " - $" + price); }
    public static void main(String[] args) {
        new CarShowroom("Honda Civic", 2025, 24500).display();
    }
}
