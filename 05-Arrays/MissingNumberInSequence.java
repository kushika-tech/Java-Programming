public class MissingNumberInSequence {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int n = 6, expected = n * (n + 1) / 2, actual = 0;
        for (int x : arr) actual += x;
        System.out.println("Missing number: " + (expected - actual));
    }
}
