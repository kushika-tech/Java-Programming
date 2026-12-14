public class ScalarMatrixMultiplication {
    public static void main(String[] args) {
        int[][] m = {{2, 4}, {6, 8}};
        int k = 3;
        for (int[] r : m) { for (int v : r) System.out.print((v * k) + " "); System.out.println(); }
    }
}
