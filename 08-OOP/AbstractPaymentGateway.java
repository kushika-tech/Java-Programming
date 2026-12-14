abstract class Payment { abstract void pay(double amount); }
class UPIPayment extends Payment { void pay(double amount) { System.out.println("Paid Rs." + amount + " via UPI"); } }
public class AbstractPaymentGateway {
    public static void main(String[] args) {
        Payment p = new UPIPayment();
        p.pay(1250);
    }
}
