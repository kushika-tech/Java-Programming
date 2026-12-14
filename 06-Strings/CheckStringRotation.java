public class CheckStringRotation {
    public static void main(String[] args) {
        String s1 = "ABCD", s2 = "CDAB";
        boolean isRot = s1.length() == s2.length() && (s1 + s1).contains(s2);
        System.out.println("Is Rotation: " + isRot);
    }
}
