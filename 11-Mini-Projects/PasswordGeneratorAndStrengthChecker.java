import java.security.SecureRandom;
public class PasswordGeneratorAndStrengthChecker {
    public static void main(String[] args) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#";
        SecureRandom rnd = new SecureRandom();
        StringBuilder pwd = new StringBuilder();
        for (int i = 0; i < 10; i++) pwd.append(chars.charAt(rnd.nextInt(chars.length())));
        System.out.println("Generated Password: " + pwd);
    }
}
