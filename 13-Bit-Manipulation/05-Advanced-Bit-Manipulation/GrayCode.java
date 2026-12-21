import java.util.Scanner;

public class GrayCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bits: ");
        int n = sc.nextInt();

        if (n < 0 || n > 16) {
            System.out.println("Enter bits between 0 and 16");
            return;
        }

        int total = 1 << n;

        System.out.println("Gray Code Sequence:");

        for (int i = 0; i < total; i++) {
            int gray = i ^ (i >> 1);

            System.out.println(gray);
        }
    }
}
