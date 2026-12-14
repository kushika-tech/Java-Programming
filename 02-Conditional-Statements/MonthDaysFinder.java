import java.util.Scanner;
public class MonthDaysFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month (1-12) and year: ");
        int m = sc.nextInt(), y = sc.nextInt();
        int days = switch (m) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> ((y % 4 == 0 && y % 100 != 0) || (y % 400 == 0)) ? 29 : 28;
            default -> -1;
        };
        System.out.println(days == -1 ? "Invalid Month" : "Days: " + days);
        sc.close();
    }
}
