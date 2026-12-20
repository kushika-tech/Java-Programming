import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements from 0 to " + n + ":");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = n;

        for (int i = 0; i < n; i++) {
            result ^= i ^ arr[i];
        }

        System.out.println("Missing Number: " + result);
    }
}
