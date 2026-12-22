
import java.util.Scanner;

public class StringCompression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String result = "";

        int count = 1;

        for (int i = 1; i <= str.length(); i++) {
            if (i < str.length() &&
                    str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                if (i > 0) {
                    result += str.charAt(i - 1) + "" + count;
                }
                count = 1;
            }
        }

        System.out.println("Compressed string: " + result);
    }
}
