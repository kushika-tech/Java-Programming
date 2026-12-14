import java.util.Scanner;
public class PerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), sum = 0;
        for (int i = 1; i <= n / 2; i++) if (n % i == 0) sum += i;
        System.out.println(n + (sum == n && n > 0 ? " is a Perfect Number" : " is NOT a Perfect Number"));
        sc.close();
    }
}
