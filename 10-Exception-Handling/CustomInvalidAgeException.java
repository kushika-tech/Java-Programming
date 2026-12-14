class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) { super(msg); }
}
public class CustomInvalidAgeException {
    public static void main(String[] args) {
        try { throw new InvalidAgeException("Underage candidate"); }
        catch (InvalidAgeException e) { System.out.println("Custom Error: " + e.getMessage()); }
    }
}
