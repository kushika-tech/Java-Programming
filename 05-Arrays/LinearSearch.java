public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {14, 27, 35, 42, 59};
        int target = 35, idx = -1;
        for (int i = 0; i < arr.length; i++) if (arr[i] == target) { idx = i; break; }
        System.out.println("Index of " + target + ": " + idx);
    }
}
