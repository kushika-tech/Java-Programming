public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 12, 16, 23, 38};
        int target = 16, l = 0, r = arr.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (arr[mid] == target) { ans = mid; break; }
            if (arr[mid] < target) l = mid + 1; else r = mid - 1;
        }
        System.out.println("Found at index: " + ans);
    }
}
