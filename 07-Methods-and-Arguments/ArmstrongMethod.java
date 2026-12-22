import java.util.Scanner;

public class ArmstrongMethod {
    static boolean isArmstrong(int n) {
        if (n < 0) {
            return false;
        }

        int original = n;
        int digits = String.valueOf(n).length();
        int sum = 0;

        do {
            int digit = n % 10;
            sum += (int) Math.pow(digit, digits);
            n /= 10;
        } while (n > 0);

        return sum == original;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println(isArmstrong(n) ? "Armstrong Number" : "Not Armstrong");
        sc.close();
    }
}
