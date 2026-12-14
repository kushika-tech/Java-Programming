public class SaddlePointFinder {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for (int i = 0; i < m.length; i++) {
            int minCol = 0;
            for (int j = 1; j < m[i].length; j++) if (m[i][j] < m[i][minCol]) minCol = j;
            boolean saddle = true;
            for (int k = 0; k < m.length; k++) if (m[k][minCol] > m[i][minCol]) saddle = false;
            if (saddle) System.out.println("Saddle Point: " + m[i][minCol]);
        }
    }
}
