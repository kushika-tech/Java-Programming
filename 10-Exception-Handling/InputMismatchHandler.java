import java.util.*;
public class InputMismatchHandler {
    public static void main(String[] args) {
        Scanner sc = new Scanner("notAnInt");
        try { int x = sc.nextInt(); System.out.println(x); }
        catch (InputMismatchException e) { System.out.println("Expected an integer input!"); }
        finally { sc.close(); }
    }
}
