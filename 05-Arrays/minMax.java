public class minMax {
    public static void main(String[] args) {
        int[] arr = {45, 12, 89, 3, 67};
        int min = arr[0], max = arr[0];
        for (int x : arr) {
            if (x < min) min = x;
            if (x > max) max = x;
        }
        System.out.println("Min: " + min + ", Max: " + max);
    }
}
