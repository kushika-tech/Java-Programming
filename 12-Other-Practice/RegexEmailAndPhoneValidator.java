public class RegexEmailAndPhoneValidator {
    public static void main(String[] args) {
        String email = "dev@example.com";
        System.out.println("Valid email: " + email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));
    }
}
