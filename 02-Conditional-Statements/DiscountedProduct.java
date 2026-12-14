import java.util.Scanner;
public class DiscountedProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter product price: ");
        double price = sc.nextDouble();
        double discount = price >= 1000 ? 0.15 : 0.05;
        System.out.println("Final Price after discount: " + (price * (1 - discount)));
        sc.close();
    }
}
