// This program finds the duplicate when the array contains numbers from 1 to n-1, with exactly one duplicated value.
import java.util.Scanner;

public class FindDuplicateUsingXOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements from 1 to " + (n - 1) + ":");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = 0;

        for (int i = 1; i < n; i++) {
            result ^= i;
        }

        for (int num : arr) {
            result ^= num;
        }

        System.out.println("Duplicate Number: " + result);
    }
}
