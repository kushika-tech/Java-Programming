public class MainAndSecondaryDiagonalSum {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int mainD = 0, secD = 0, n = m.length;
        for (int i = 0; i < n; i++) { mainD += m[i][i]; secD += m[i][n - 1 - i]; }
        System.out.println("Main: " + mainD + ", Secondary: " + secD);
    }
}
