
import java.util.Scanner;

public class SubstringOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter main string: ");
        String str = sc.nextLine();

        System.out.print("Enter substring: ");
        String sub = sc.nextLine();

        if (sub.isEmpty()) {
            System.out.println("Substring cannot be empty");
            return;
        }

        int count = 0;

        for (int i = 0; i <= str.length() - sub.length(); i++) {
            if (str.startsWith(sub, i)) {
                count++;
            }
        }

        System.out.println("Occurrences = " + count);
    }
}
