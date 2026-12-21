// Calculate the total Hamming distance between all pairs of array elements.
import java.util.Scanner;

public class TotalHammingDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long result = 0;

        for (int i = 0; i < 32; i++) {
            long ones = 0;

            for (int num : arr) {
                if ((num & (1 << i)) != 0) {
                    ones++;
                }
            }

            long zeros = n - ones;

            result += ones * zeros;
        }

        System.out.println("Total Hamming Distance: " + result);
    }
}
