public class ArithmeticExceptionDemo {
    public static void main(String[] args) {
        int a = 25, b = 0;
        try { System.out.println(a / b); }
        catch (ArithmeticException e) { System.out.println("Cannot divide by zero!"); }
    }
}
