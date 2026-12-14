public class SparseMatrixCheck {
    public static void main(String[] args) {
        int[][] m = {{0, 0, 3}, {0, 0, 0}, {4, 0, 0}};
        int zeros = 0, total = m.length * m[0].length;
        for (int[] r : m) for (int v : r) if (v == 0) zeros++;
        System.out.println("Sparse: " + (zeros > total / 2));
    }
}
