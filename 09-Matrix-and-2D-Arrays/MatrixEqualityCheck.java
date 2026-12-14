import java.util.Arrays;
public class MatrixEqualityCheck {
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}}, b = {{1, 2}, {3, 4}};
        System.out.println("Equal: " + Arrays.deepEquals(a, b));
    }
}
