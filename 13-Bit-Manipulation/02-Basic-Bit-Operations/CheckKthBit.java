import java.util.Scanner;

public class CheckKthBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.print("Enter bit position: ");
        int k = sc.nextInt();

        if ((n & (1 << k)) != 0) {
            System.out.println("Kth bit is Set");
        } else {
            System.out.println("Kth bit is Not Set");
        }
    }
}
