public class MaxOfThreeMethod {
    static int maxOfThree(int a, int b, int c) { return Math.max(a, Math.max(b, c)); }
    public static void main(String[] args) {
        System.out.println("Max: " + maxOfThree(14, 29, 8));
    }
}
