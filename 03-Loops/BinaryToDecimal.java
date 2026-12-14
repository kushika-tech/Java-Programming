import java.util.Scanner;
public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary number: ");
        long bin = sc.nextLong();
        int dec = 0, base = 1;
        while (bin > 0) { dec += (bin % 10) * base; bin /= 10; base *= 2; }
        System.out.println("Decimal: " + dec);
        sc.close();
    }
}
