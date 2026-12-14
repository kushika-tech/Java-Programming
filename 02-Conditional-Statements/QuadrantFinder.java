import java.util.Scanner;
public class QuadrantFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x and y: ");
        int x = sc.nextInt(), y = sc.nextInt();
        if (x > 0 && y > 0) System.out.println("Quadrant I");
        else if (x < 0 && y > 0) System.out.println("Quadrant II");
        else if (x < 0 && y < 0) System.out.println("Quadrant III");
        else if (x > 0 && y < 0) System.out.println("Quadrant IV");
        else System.out.println("On Axis / Origin");
        sc.close();
    }
}
