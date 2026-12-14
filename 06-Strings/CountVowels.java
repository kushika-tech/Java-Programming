import java.util.Scanner;
public class CountVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String s = sc.nextLine().toLowerCase();
        int count = 0;
        for (char c : s.toCharArray()) if ("aeiou".indexOf(c) != -1) count++;
        System.out.println("Vowels: " + count);
        sc.close();
    }
}
