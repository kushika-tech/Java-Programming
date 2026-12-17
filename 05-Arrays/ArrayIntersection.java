
import java.util.Scanner;

public class ArrayIntersection {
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

        System.out.println("Intersection:");

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < m; j++) {
                if (arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }

            boolean printed = false;

            for (int j = 0; j < i; j++) {
                if (arr1[i] == arr1[j]) {
                    printed = true;
                    break;
                }
            }

            if (found && !printed) {
                System.out.print(arr1[i] + " ");
            }
        }
    }
}
