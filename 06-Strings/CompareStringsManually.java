public class CompareStringsManually {
    public static void main(String[] args) {
        String a = "Hello", b = "Hello";
        boolean eq = a.length() == b.length();
        for (int i = 0; eq && i < a.length(); i++) if (a.charAt(i) != b.charAt(i)) eq = false;
        System.out.println("Equal: " + eq);
    }
}
