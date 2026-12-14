public class NumberFormatExceptionDemo {
    public static void main(String[] args) {
        try { int n = Integer.parseInt("abc"); }
        catch (NumberFormatException e) { System.out.println("Invalid numeric string!"); }
    }
}
