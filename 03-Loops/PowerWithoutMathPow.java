import java.util.Scanner;
public class PowerWithoutMathPow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base and exponent: ");
        int base = sc.nextInt(), exp = sc.nextInt();
        long res = 1;
        for (int i = 0; i < exp; i++) res *= base;
        System.out.println("Result: " + res);
        sc.close();
    }
}
