public class HollowRectanglePattern {
    public static void main(String[] args) {
        int r = 5, c = 7;
        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                System.out.print((i == 1 || i == r || j == 1 || j == c) ? "* " : "  ");
            }
            System.out.println();
        }
    }
}
