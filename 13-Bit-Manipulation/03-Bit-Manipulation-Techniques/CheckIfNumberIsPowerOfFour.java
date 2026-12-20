import java.util.Scanner;

public class CheckIfNumberIsPowerOfFour {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0) {
            System.out.println("Power of Four");
        } else {
            System.out.println("Not a Power of Four");
        }
    }
}
