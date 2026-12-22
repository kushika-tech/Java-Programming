import java.util.Scanner;

public class AreaOfCircleMethod {
    static double area(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        System.out.println("Area = " + area(radius));
        sc.close();
    }
}
