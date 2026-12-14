public class MaxRowSumIndex {
    public static void main(String[] args) {
        int[][] m = {{1, 2}, {9, 8}, {3, 4}};
        int maxSum = Integer.MIN_VALUE, idx = -1;
        for (int i = 0; i < m.length; i++) {
            int s = 0; for (int v : m[i]) s += v;
            if (s > maxSum) { maxSum = s; idx = i; }
        }
        System.out.println("Max sum row index: " + idx + " (Sum=" + maxSum + ")");
    }
}
