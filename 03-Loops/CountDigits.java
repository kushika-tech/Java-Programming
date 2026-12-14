import java.util.Scanner;
public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = Math.abs(sc.nextInt()), count = (n == 0) ? 1 : 0;
        while (n > 0) { count++; n /= 10; }
        System.out.println("Digits: " + count);
        sc.close();
    }
}
