public class jaggedArraySum {
    public static void main(String[] args) {
        int[][] jagged = {{1, 2}, {3, 4, 5}, {6}};
        int sum = 0;
        for (int[] row : jagged) for (int val : row) sum += val;
        System.out.println("Jagged Array Sum: " + sum);
    }
}
