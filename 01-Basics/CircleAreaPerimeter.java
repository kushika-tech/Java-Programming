import java.util.Scanner;
public class CircleAreaPerimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        System.out.printf("Area: %.2f, Circumference: %.2f%n", Math.PI * r * r, 2 * Math.PI * r);
        sc.close();
    }
}
