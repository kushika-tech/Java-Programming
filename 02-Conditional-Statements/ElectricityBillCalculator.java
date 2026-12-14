import java.util.Scanner;
public class ElectricityBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();
        double bill = units <= 100 ? units * 1.5 : units <= 300 ? 150 + (units - 100) * 2.5 : 650 + (units - 300) * 4.0;
        System.out.println("Total Bill: Rs. " + bill);
        sc.close();
    }
}
