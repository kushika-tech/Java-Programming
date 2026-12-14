public class MatrixTranspose {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}};
        for (int j = 0; j < m[0].length; j++) {
            for (int i = 0; i < m.length; i++) System.out.print(m[i][j] + " ");
            System.out.println();
        }
    }
}
