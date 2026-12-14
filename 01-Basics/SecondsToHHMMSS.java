import java.util.Scanner;
public class SecondsToHHMMSS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter seconds: ");
        int sec = sc.nextInt();
        System.out.printf("%02d:%02d:%02d%n", sec / 3600, (sec % 3600) / 60, sec % 60);
        sc.close();
    }
}
