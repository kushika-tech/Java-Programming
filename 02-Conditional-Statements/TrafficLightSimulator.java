import java.util.Scanner;
public class TrafficLightSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter light color (RED/YELLOW/GREEN): ");
        String light = sc.next().toUpperCase();
        switch (light) {
            case "RED" -> System.out.println("STOP");
            case "YELLOW" -> System.out.println("READY / SLOW DOWN");
            case "GREEN" -> System.out.println("GO");
            default -> System.out.println("Invalid Signal");
        }
        sc.close();
    }
}
