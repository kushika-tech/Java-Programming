import java.util.Scanner;
public class AnagramChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string 1: ");
        String s1 = sc.nextLine().replaceAll("\\s", "").toLowerCase();
        System.out.print("Enter string 2: ");
        String s2 = sc.nextLine().replaceAll("\\s", "").toLowerCase();
        if (s1.length() != s2.length()) {
            System.out.println("Not Anagrams");
        } else {
            StringBuilder sb = new StringBuilder(s2);
            for (char c : s1.toCharArray()) {
                int idx = sb.indexOf(String.valueOf(c));
                if (idx == -1) { System.out.println("Not Anagrams"); sc.close(); return; }
                sb.deleteCharAt(idx);
            }
            System.out.println(sb.length() == 0 ? "Anagrams" : "Not Anagrams");
        }
        sc.close();
    }
}
