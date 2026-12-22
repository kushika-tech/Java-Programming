import java.util.Scanner;

public class PassStringToMethod {
    static void displayLength(String str) {
        System.out.println("String length = " + str.length());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        displayLength(str);
        sc.close();
    }
}
