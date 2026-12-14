import java.util.Scanner;
public class SimpleSwitchCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num1, operator (+,-,*,/), num2: ");
        double a = sc.nextDouble();
        char op = sc.next().charAt(0);
        double b = sc.nextDouble();
        switch (op) {
            case '+' -> System.out.println(a + b);
            case '-' -> System.out.println(a - b);
            case '*' -> System.out.println(a * b);
            case '/' -> System.out.println(b != 0 ? a / b : "Divide by zero");
            default -> System.out.println("Invalid operator");
        }
        sc.close();
    }
}
