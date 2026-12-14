public class RowAndColumnSum {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}};
        for (int i = 0; i < m.length; i++) {
            int rSum = 0;
            for (int v : m[i]) rSum += v;
            System.out.println("Row " + i + " sum: " + rSum);
        }
    }
}
