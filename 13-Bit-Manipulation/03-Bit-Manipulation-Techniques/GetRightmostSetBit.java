import java.util.Scanner;

public class GetRightmostSetBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("No set bit found");
        } else {
            int result = n & -n;
            System.out.println("Rightmost set bit value: " + result);
        }
    }
}
