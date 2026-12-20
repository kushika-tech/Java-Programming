import java.util.Scanner;

public class UnsignedRightShift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.print("Enter shift positions: ");
        int k = sc.nextInt();

        System.out.println("Unsigned Right Shift: " + (n >>> k));
    }
}
