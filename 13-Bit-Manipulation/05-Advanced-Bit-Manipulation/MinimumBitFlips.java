// Find the minimum number of bit flips required to convert one number into another.
import java.util.Scanner;

public class MinimumBitFlips {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start number: ");
        int start = sc.nextInt();

        System.out.print("Enter goal number: ");
        int goal = sc.nextInt();

        int xor = start ^ goal;
        int count = 0;

        while (xor != 0) {
            xor = xor & (xor - 1);
            count++;
        }

        System.out.println("Minimum Bit Flips: " + count);
    }
}
