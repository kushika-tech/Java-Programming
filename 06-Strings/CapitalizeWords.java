
import java.util.Scanner;

public class CapitalizeWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String[] words = str.toLowerCase().split("\\s+");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                result += Character.toUpperCase(words[i].charAt(0))
                        + words[i].substring(1) + " ";
            }
        }

        System.out.println("Result: " + result.trim());
    }
}
