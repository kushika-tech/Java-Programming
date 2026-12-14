import java.util.Scanner;
public class ProfitOrLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Cost Price and Selling Price: ");
        double cp = sc.nextDouble(), sp = sc.nextDouble();
        if (sp > cp) System.out.printf("Profit: %.2f%%%n", ((sp - cp) / cp) * 100);
        else if (cp > sp) System.out.printf("Loss: %.2f%%%n", ((cp - sp) / cp) * 100);
        else System.out.println("No Profit No Loss");
        sc.close();
    }
}
