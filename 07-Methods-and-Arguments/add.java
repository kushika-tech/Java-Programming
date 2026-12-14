import java.util.*;
class addition {
    public static int calculate(int a, int b) { return a + b; }
    public static double calculate(double c, double d) { return c + d; }
    public static String calculate(char e, char f) { return "" + e + f; }
}
public class add {
    public static void main(String[] args) {
        System.out.println("Addition(int): " + addition.calculate(10, 20));
        System.out.println("Addition(double): " + addition.calculate(5.5, 4.5));
        System.out.println("Addition(char): " + addition.calculate('A', 'B'));
    }
}
