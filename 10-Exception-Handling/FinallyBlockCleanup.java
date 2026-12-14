public class FinallyBlockCleanup {
    public static void main(String[] args) {
        try { System.out.println("Executing task..."); }
        finally { System.out.println("Finally block always runs for cleanup."); }
    }
}
