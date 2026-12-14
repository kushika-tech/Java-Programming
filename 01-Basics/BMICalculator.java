import java.util.Scanner;
public class BMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter weight (kg) and height (m): ");
        double w = sc.nextDouble(), h = sc.nextDouble();
        double bmi = w / (h * h);
        System.out.printf("BMI: %.2f%n", bmi);
        sc.close();
    }
}
