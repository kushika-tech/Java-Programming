public class IdentityMatrixCheck {
    public static void main(String[] args) {
        int[][] m = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        boolean id = true;
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m.length; j++)
                if ((i == j && m[i][j] != 1) || (i != j && m[i][j] != 0)) id = false;
        System.out.println("Identity: " + id);
    }
}
