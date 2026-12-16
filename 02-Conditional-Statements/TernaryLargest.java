import java.util.Scanner;

public class TernaryLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int largest = (a > b) ? a : b;

        System.out.println("Largest: " + largest);

        sc.close();
    }
}
