import java.util.Scanner;
public class StrongNumber {
    static int fact(int d) { int f = 1; for (int i = 2; i <= d; i++) f *= i; return f; }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt(), orig = n, sum = 0;
        while (n > 0) { sum += fact(n % 10); n /= 10; }
        System.out.println(sum == orig ? "Strong Number" : "Not Strong Number");
        sc.close();
    }
}
