import java.util.Scanner;
public class Account {
    static double bal;
    public static double startAccount() { bal = 500; return bal; }
    public static double deposit(double amt) { bal = bal + amt; return bal; }
    public static double withdrawal(double amt) {
        if (amt > bal) { System.out.println("Insufficient Balance"); return bal; }
        bal -= amt;
        return bal;
    }
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.println("Initial balance : " + Account.startAccount());
        System.out.print("Enter amount to deposit: ");
        double depositAmt = a.nextDouble();
        System.out.println("Balance after deposit: " + Account.deposit(depositAmt));
        System.out.print("Enter amount to withdraw: ");
        double withdrawAmt = a.nextDouble();
        System.out.println("Balance after withdrawal: " + Account.withdrawal(withdrawAmt));
        a.close();
    }
}
