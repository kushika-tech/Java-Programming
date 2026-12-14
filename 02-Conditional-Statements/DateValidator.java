import java.util.Scanner;
public class DateValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day, month, year: ");
        int d = sc.nextInt(), m = sc.nextInt(), y = sc.nextInt();
        boolean leap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        int maxD = switch (m) {
            case 1,3,5,7,8,10,12 -> 31;
            case 4,6,9,11 -> 30;
            case 2 -> leap ? 29 : 28;
            default -> 0;
        };
        System.out.println((y > 0 && d >= 1 && d <= maxD) ? "Valid Date" : "Invalid Date");
        sc.close();
    }
}
