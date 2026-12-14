import java.util.Scanner;
public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();
        StringBuilder bin = new StringBuilder();
        while (n > 0) { bin.append(n % 2); n /= 2; }
        System.out.println("Binary: " + (bin.length() == 0 ? "0" : bin.reverse()));
        sc.close();
    }
}
