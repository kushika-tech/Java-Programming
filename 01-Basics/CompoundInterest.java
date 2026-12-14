import java.util.Scanner;
public class CompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal, Rate, Time: ");
        double p = sc.nextDouble(), r = sc.nextDouble(), t = sc.nextDouble();
        double amount = p * Math.pow(1 + r / 100.0, t);
        System.out.printf("Compound Interest: %.2f, Amount: %.2f%n", (amount - p), amount);
        sc.close();
    }
}
