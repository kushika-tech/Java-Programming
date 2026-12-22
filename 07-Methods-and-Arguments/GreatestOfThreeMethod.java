import java.util.Scanner;

public class GreatestOfThreeMethod {
    static int greatest(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println("Greatest = " + greatest(a, b, c));
        sc.close();
    }
}
