import java.util.Scanner;
public class DaysToYearsWeeksDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total days: ");
        int totalDays = sc.nextInt();
        int years = totalDays / 365;
        int weeks = (totalDays % 365) / 7;
        int days = (totalDays % 365) % 7;
        System.out.println(years + " Years, " + weeks + " Weeks, " + days + " Days");
        sc.close();
    }
}
