import java.util.Scanner;

public class SimpleInterestMethod {
    static double calculateInterest(double p, double r, double t) {
        return (p * r * t) / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal, rate and time: ");
        double p = sc.nextDouble();
        double r = sc.nextDouble();
        double t = sc.nextDouble();

        System.out.println("Simple Interest = " + calculateInterest(p, r, t));
        sc.close();
    }
}
