import java.util.Scanner;

public class AreaOfRectangleMethod {
    static double area(double length, double breadth) {
        return length * breadth;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length and breadth: ");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();

        System.out.println("Area = " + area(length, breadth));
        sc.close();
    }
}
