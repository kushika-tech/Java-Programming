
import java.util.Scanner;

public class ReverseEachWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String[] words = str.split(" ", -1);
        String result = "";

        for (int i = 0; i < words.length; i++) {
            for (int j = words[i].length() - 1; j >= 0; j--) {
                result += words[i].charAt(j);
            }

            if (i < words.length - 1) {
                result += " ";
            }
        }

        System.out.println("Result: " + result);
    }
}
