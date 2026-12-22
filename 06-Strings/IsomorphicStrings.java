
import java.util.Scanner;

public class IsomorphicStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s = sc.nextLine();

        System.out.print("Enter second string: ");
        String t = sc.nextLine();

        boolean[] used = new boolean[65536];
        int[] map = new int[65536];

        boolean isomorphic = true;

        if (s.length() != t.length()) {
            isomorphic = false;
        } else {
            for (int i = 0; i < s.length(); i++) {
                char a = s.charAt(i);
                char b = t.charAt(i);

                if (map[a] == 0 && !used[b]) {
                    map[a] = b + 1;
                    used[b] = true;
                } else if (map[a] != b + 1) {
                    isomorphic = false;
                    break;
                }
            }
        }

        if (isomorphic) {
            System.out.println("Isomorphic Strings");
        } else {
            System.out.println("Not Isomorphic Strings");
        }
    }
}
