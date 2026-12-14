public class PrintBoundaryElements {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int r = m.length, c = m[0].length;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++)
                System.out.print((i == 0 || i == r - 1 || j == 0 || j == c - 1) ? m[i][j] + " " : "  ");
            System.out.println();
        }
    }
}
