import java.util.Scanner;

public class NonStaticMethodExample {
    int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        NonStaticMethodExample obj = new NonStaticMethodExample();

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Product = " + obj.multiply(a, b));
        sc.close();
    }
}
