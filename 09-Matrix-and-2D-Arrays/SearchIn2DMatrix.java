public class SearchIn2DMatrix {
    public static void main(String[] args) {
        int[][] m = {{10, 20}, {30, 40}};
        int target = 30;
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m[0].length; j++)
                if (m[i][j] == target) System.out.println("Found at (" + i + "," + j + ")");
    }
}
