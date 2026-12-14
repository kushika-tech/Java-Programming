public class NestedTryCatch {
    public static void main(String[] args) {
        try {
            try { int a = 5 / 0; }
            catch (ArithmeticException e) { System.out.println("Inner catch: " + e); }
            int[] arr = new int[1]; arr[2] = 10;
        } catch (ArrayIndexOutOfBoundsException e) { System.out.println("Outer catch: " + e); }
    }
}
