public class RecursivePalindromeCheck {
    static boolean isPal(String s, int l, int r) {
        if (l >= r) return true;
        return s.charAt(l) == s.charAt(r) && isPal(s, l + 1, r - 1);
    }
    public static void main(String[] args) {
        String w = "racecar";
        System.out.println(w + " palindrome? " + isPal(w, 0, w.length() - 1));
    }
}
