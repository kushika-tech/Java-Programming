import java.util.Scanner;

public class CountUnsetBits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.print("Enter bit width (1-32): ");
        int width = sc.nextInt();

        if (width < 1 || width > 32) {
            System.out.println("Invalid bit width");
            return;
        }

        int count = 0;

        for (int i = 0; i < width; i++) {
            if ((n & (1 << i)) == 0) {
                count++;
            }
        }

        System.out.println("Unset Bits: " + count);
    }
}
