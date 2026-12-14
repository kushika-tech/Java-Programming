class WeakPasswordException extends Exception {
    WeakPasswordException(String msg) { super(msg); }
}
public class CustomWeakPasswordException {
    static void validate(String pwd) throws WeakPasswordException {
        if (pwd.length() < 8) throw new WeakPasswordException("Password too short!");
    }
    public static void main(String[] args) {
        try { validate("12345"); } catch (WeakPasswordException e) { System.out.println(e.getMessage()); }
    }
}
