import java.util.Scanner;

public class FindPositionOfRightmostSetBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("No set bit found");
        } else {
            int position = 1;

            while ((n & 1) == 0) {
                n >>>= 1;
                position++;
            }

            System.out.println("Position of rightmost set bit: " + position);
        }
    }
}
