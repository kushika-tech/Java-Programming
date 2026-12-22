import java.util.Scanner;

public class PowerMethod {
    static long power(int base, int exponent) {
        long result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base and non-negative exponent: ");
        int base = sc.nextInt();
        int exponent = sc.nextInt();

        if (exponent < 0 || exponent > 63) {
            System.out.println("Enter an exponent between 0 and 63.");
        } else {
            System.out.println("Result = " + power(base, exponent));
        }

        sc.close();
    }
}
