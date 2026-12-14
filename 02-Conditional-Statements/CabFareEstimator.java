import java.util.Scanner;
public class CabFareEstimator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter distance (km) and peak hour (true/false): ");
        double km = sc.nextDouble();
        boolean peak = sc.nextBoolean();
        double fare = 50 + (km * 12);
        if (peak) fare *= 1.25;
        System.out.printf("Estimated Cab Fare: Rs. %.2f%n", fare);
        sc.close();
    }
}
