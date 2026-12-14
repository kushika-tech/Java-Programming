import java.util.Scanner;
public class QuotientAndRemainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend and divisor: ");
        int dividend = sc.nextInt(), divisor = sc.nextInt();
        System.out.println("Quotient: " + (dividend / divisor) + ", Remainder: " + (dividend % divisor));
        sc.close();
    }
}
