import java.util.Scanner;

public class AreaOfRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double breadth = sc.nextDouble();

        System.out.println("Area = " + (length * breadth));
        System.out.println("Perimeter = " + (2 * (length + breadth)));

        sc.close();
    }
}
