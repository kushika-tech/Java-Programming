import java.util.Scanner;
class addition1 {
    public static int calculate(int a, int b) { return a + b; }
}
public class ADD1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = s.nextInt(), b = s.nextInt();
        System.out.println("Addition: " + addition1.calculate(a, b));
        s.close();
    }
}
