import java.util.Scanner;

public class BitwiseOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Bitwise OR: " + (a | b));
    }
}
