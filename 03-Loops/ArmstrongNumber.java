import java.util.Scanner;
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt(), orig = n, sum = 0, digits = String.valueOf(n).length();
        while (n > 0) { sum += Math.pow(n % 10, digits); n /= 10; }
        System.out.println(sum == orig ? "Armstrong Number" : "Not Armstrong");
        sc.close();
    }
}
