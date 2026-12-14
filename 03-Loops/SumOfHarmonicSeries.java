import java.util.Scanner;
public class SumOfHarmonicSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        double sum = 0;
        for (int i = 1; i <= n; i++) sum += 1.0 / i;
        System.out.printf("Harmonic Sum: %.4f%n", sum);
        sc.close();
    }
}
