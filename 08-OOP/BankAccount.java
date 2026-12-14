public class BankAccount {
    private String holder;
    private double balance;
    public BankAccount(String holder, double balance) { this.holder = holder; this.balance = balance; }
    public void deposit(double amt) { if (amt > 0) balance += amt; }
    public void withdraw(double amt) { if (amt <= balance) balance -= amt; }
    public void statement() { System.out.println(holder + " | Balance: $" + balance); }
    public static void main(String[] args) {
        BankAccount b = new BankAccount("Rohan", 2500);
        b.deposit(1000); b.withdraw(400); b.statement();
    }
}
