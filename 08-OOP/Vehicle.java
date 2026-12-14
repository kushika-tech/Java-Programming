class BaseVehicle {
    void start() { System.out.println("Vehicle engine started"); }
}
public class Vehicle extends BaseVehicle {
    void honk() { System.out.println("Beep Beep!"); }
    public static void main(String[] args) {
        Vehicle v = new Vehicle(); v.start(); v.honk();
    }
}
