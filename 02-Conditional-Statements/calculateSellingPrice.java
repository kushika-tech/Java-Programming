import java.util.Scanner;
public class calculateSellingPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Cost Price and Profit %: ");
        double cp = sc.nextDouble(), profitPct = sc.nextDouble();
        double sp = cp + (cp * profitPct / 100.0);
        System.out.println("Selling Price: " + sp);
        sc.close();
    }
}
