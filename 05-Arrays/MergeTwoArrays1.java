
import java.util.Scanner;

public class MergeTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        int[] arr1 = new int[n];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        int[] arr2 = new int[m];

        System.out.println("Enter second array elements:");
        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        int[] result = new int[n + m];

        for (int i = 0; i < n; i++) {
            result[i] = arr1[i];
        }

        for (int i = 0; i < m; i++) {
            result[n + i] = arr2[i];
        }

        System.out.println("Merged array:");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
