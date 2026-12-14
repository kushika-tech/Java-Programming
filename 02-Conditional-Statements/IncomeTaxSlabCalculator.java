import java.util.Scanner;
public class IncomeTaxSlabCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter annual income: ");
        double inc = sc.nextDouble(), tax = 0;
        if (inc > 1000000) tax = (inc - 1000000) * 0.30 + 112500;
        else if (inc > 500000) tax = (inc - 500000) * 0.20 + 12500;
        else if (inc > 250000) tax = (inc - 250000) * 0.05;
        System.out.println("Estimated Tax: " + tax);
        sc.close();
    }
}
