
import java.util.Scanner;

public class LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int maxLength = 0;
        int start = 0;
        int bestStart = 0;

        int[] lastSeen = new int[65536];

        for (int i = 0; i < 65536; i++) {
            lastSeen[i] = -1;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (lastSeen[ch] >= start) {
                start = lastSeen[ch] + 1;
            }

            lastSeen[ch] = i;

            if (i - start + 1 > maxLength) {
                maxLength = i - start + 1;
                bestStart = start;
            }
        }

        System.out.println("Longest substring: "
                + str.substring(bestStart, bestStart + maxLength));
        System.out.println("Length: " + maxLength);
    }
}
