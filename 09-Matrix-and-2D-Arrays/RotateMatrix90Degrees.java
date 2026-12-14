public class RotateMatrix90Degrees {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int n = m.length;
        for (int j = 0; j < n; j++) {
            for (int i = n - 1; i >= 0; i--) System.out.print(m[i][j] + " ");
            System.out.println();
        }
    }
}
