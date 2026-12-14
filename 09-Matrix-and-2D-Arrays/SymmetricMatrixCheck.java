public class SymmetricMatrixCheck {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {2, 4, 5}, {3, 5, 6}};
        boolean sym = true;
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m.length; j++) if (m[i][j] != m[j][i]) sym = false;
        System.out.println("Symmetric: " + sym);
    }
}
