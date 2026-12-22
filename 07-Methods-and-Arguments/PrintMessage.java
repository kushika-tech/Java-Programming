import java.util.Scanner;

public class PrintMessage {
    static void displayMessage(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a message: ");
        String message = sc.nextLine();

        displayMessage(message);
        sc.close();
    }
}
