import java.util.Scanner;

public class XORFromOneToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int result;

        if (n % 4 == 0) {
            result = n;
        } else if (n % 4 == 1) {
            result = 1;
        } else if (n % 4 == 2) {
            result = n + 1;
        } else {
            result = 0;
        }

        System.out.println("XOR from 1 to " + n + ": " + result);
    }
}
