public class MultiCatchPipeOperator {
    public static void main(String[] args) {
        try { int x = Integer.parseInt("NaN") / 0; }
        catch (ArithmeticException | NumberFormatException e) {
            System.out.println("Caught multi-exception: " + e.getClass().getSimpleName());
        }
    }
}
