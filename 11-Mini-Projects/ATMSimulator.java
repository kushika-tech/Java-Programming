public class ATMSimulator {
    public static void main(String[] args) {
        int pin = 1234, enteredPin = 1234;
        double balance = 10000;
        if (pin == enteredPin) {
            balance -= 2500;
            System.out.println("Withdrawn 2500. Remaining Balance: " + balance);
        } else System.out.println("Invalid PIN");
    }
}
