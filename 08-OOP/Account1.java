import java.util.Scanner;
public class Account1 {
    double bal;
    Account1() { bal = 0; }
    Account1(double amt) { bal = amt; }
    Account1(double amt, double depositAmt, double withdrawAmt) {
        bal = amt + depositAmt;
        if (withdrawAmt <= bal) bal -= withdrawAmt;
        else System.out.println("Withdrawal failed: Insufficient Balance");
    }
    public void displayBalance() { System.out.println("Final Balance: " + bal); }
    public static void main(String[] args) {
        Account1 acc = new Account1(1000, 500, 300);
        acc.displayBalance();
    }
}
