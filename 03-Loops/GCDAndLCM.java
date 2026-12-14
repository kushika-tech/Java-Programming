import java.util.Scanner;
public class GCDAndLCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), x = a, y = b;
        while (y != 0) { int t = y; y = x % y; x = t; }
        System.out.println("GCD: " + x + ", LCM: " + (a * b) / x);
        sc.close();
    }
}
