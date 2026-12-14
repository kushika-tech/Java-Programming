class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) { super(msg); }
}
public class CustomInsufficientFundsException {
    static void withdraw(double bal, double amt) throws InsufficientFundsException {
        if (amt > bal) throw new InsufficientFundsException("Short by $" + (amt - bal));
    }
    public static void main(String[] args) {
        try { withdraw(200, 500); } catch (InsufficientFundsException e) { System.out.println(e.getMessage()); }
    }
}
