import java.util.Scanner;

public class VarArgsMethod {
    static int sum(int... numbers) {
        int total = 0;

        for (int num : numbers) {
            total += num;
        }

        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid count.");
        } else {
            int[] numbers = new int[n];

            System.out.println("Enter " + n + " numbers:");
            for (int i = 0; i < n; i++) {
                numbers[i] = sc.nextInt();
            }

            System.out.println("Sum = " + sum(numbers));
        }

        sc.close();
    }
}
