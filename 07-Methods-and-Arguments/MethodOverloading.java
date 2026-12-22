import java.util.Scanner;

public class MethodOverloading {
    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.print("Enter a third integer: ");
        int c = sc.nextInt();

        System.out.println("Sum of two = " + add(a, b));
        System.out.println("Sum of three = " + add(a, b, c));

        System.out.print("Enter two decimal numbers: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        System.out.println("Decimal sum = " + add(x, y));
        sc.close();
    }
}
