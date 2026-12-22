import java.util.Scanner;

public class DivisionMethod {
    static double divide(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        if (b != 0) {
            System.out.println("Result = " + divide(a, b));
        } else {
            System.out.println("Division by zero is not allowed.");
        }

        sc.close();
    }
}
