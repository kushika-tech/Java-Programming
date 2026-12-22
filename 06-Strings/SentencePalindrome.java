
import java.util.Scanner;

public class SentencePalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "")
                            .toLowerCase();

        String reverse = "";

        for (int i = cleaned.length() - 1; i >= 0; i--) {
            reverse += cleaned.charAt(i);
        }

        if (cleaned.equals(reverse)) {
            System.out.println("Palindrome sentence");
        } else {
            System.out.println("Not a palindrome sentence");
        }
    }
}
