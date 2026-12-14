import java.util.Scanner;
public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        long sq = (long) n * n;
        System.out.println(String.valueOf(sq).endsWith(String.valueOf(n)) ? "Automorphic" : "Not Automorphic");
        sc.close();
    }
}
