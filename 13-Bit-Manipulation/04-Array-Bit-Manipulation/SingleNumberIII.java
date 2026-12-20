import java.util.Scanner;

public class SingleNumberIII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int xor = 0;

        for (int num : arr) {
            xor ^= num;
        }

        int bit = xor & -xor;

        int a = 0;
        int b = 0;

        for (int num : arr) {
            if ((num & bit) != 0) {
                a ^= num;
            } else {
                b ^= num;
            }
        }

        System.out.println("First Single Number: " + a);
        System.out.println("Second Single Number: " + b);
    }
}
