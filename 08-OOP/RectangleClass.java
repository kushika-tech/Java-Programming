public class RectangleClass {
    double l, w;
    RectangleClass(double l, double w) { this.l = l; this.w = w; }
    double area() { return l * w; }
    double perimeter() { return 2 * (l + w); }
    public static void main(String[] args) {
        RectangleClass r = new RectangleClass(5, 3);
        System.out.println("Area: " + r.area() + ", Perimeter: " + r.perimeter());
    }
}
