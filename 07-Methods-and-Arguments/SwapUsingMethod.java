import java.util.Scanner;

public class SwapUsingMethod {
    static void displaySwapped(int a, int b) {
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping:");
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        displaySwapped(a, b);
        sc.close();
    }
}
