import java.util.Scanner;

public class ToggleKthBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.print("Enter bit position: ");
        int k = sc.nextInt();

        int result = n ^ (1 << k);

        System.out.println("After toggling bit: " + result);
    }
}
