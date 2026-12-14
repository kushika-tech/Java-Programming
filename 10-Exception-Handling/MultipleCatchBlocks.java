public class MultipleCatchBlocks {
    public static void main(String[] args) {
        try {
            int[] arr = new int[2];
            arr[5] = 10 / 0;
        } catch (ArithmeticException e) { System.out.println("Math error"); }
        catch (ArrayIndexOutOfBoundsException e) { System.out.println("Index error"); }
    }
}
