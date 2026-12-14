public class ExceptionChainingDemo {
    public static void main(String[] args) {
        try {
            try { Integer.parseInt("xyz"); }
            catch (NumberFormatException e) { throw new RuntimeException("Config load failed", e); }
        } catch (RuntimeException ex) {
            System.out.println(ex.getMessage() + " | Cause: " + ex.getCause());
        }
    }
}
