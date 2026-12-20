import java.util.Scanner;

public class RightShift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.print("Enter shift positions: ");
        int k = sc.nextInt();

        System.out.println("Right Shift: " + (n >> k));
    }
}
