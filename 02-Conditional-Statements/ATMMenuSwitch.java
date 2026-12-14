import java.util.Scanner;
public class ATMMenuSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double bal = 5000;
        System.out.println("1. Balance  2. Deposit  3. Withdraw");
        int ch = sc.nextInt();
        switch (ch) {
            case 1 -> System.out.println("Balance: " + bal);
            case 2 -> { System.out.print("Amount: "); bal += sc.nextDouble(); System.out.println("New Balance: " + bal); }
            case 3 -> { System.out.print("Amount: "); double w = sc.nextDouble(); System.out.println(w <= bal ? "New Balance: " + (bal - w) : "Insufficient Funds"); }
            default -> System.out.println("Invalid Option");
        }
        sc.close();
    }
}
