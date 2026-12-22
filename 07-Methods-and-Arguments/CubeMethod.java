import java.util.Scanner;

public class CubeMethod {
    static int cube(int n) {
        return n * n * n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Cube = " + cube(n));
        sc.close();
    }
}
