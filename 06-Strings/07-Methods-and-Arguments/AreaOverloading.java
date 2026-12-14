public class AreaOverloading {
    static double area(double r) { return Math.PI * r * r; }
    static double area(double l, double w) { return l * w; }
    static double area(int b, int h) { return 0.5 * b * h; }
    public static void main(String[] args) {
        System.out.printf("Circle: %.2f, Rect: %.2f, Tri: %.2f%n", area(5.0), area(4.0, 6.0), area(3, 8));
    }
}
