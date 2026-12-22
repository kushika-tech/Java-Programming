import java.util.Scanner;

public class StaticMethodExample {
    static int calculate(int a, int b) {
        return a * b + a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Result = " + StaticMethodExample.calculate(a, b));
        sc.close();
    }
}
