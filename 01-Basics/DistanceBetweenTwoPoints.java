import java.util.Scanner;
public class DistanceBetweenTwoPoints {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1, y1, x2, y2: ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble(), x2 = sc.nextDouble(), y2 = sc.nextDouble();
        double dist = Math.hypot(x2 - x1, y2 - y1);
        System.out.printf("Distance: %.2f%n", dist);
        sc.close();
    }
}
