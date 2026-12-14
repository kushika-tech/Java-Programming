public class CopyConstructorDemo {
    String title;
    CopyConstructorDemo(String title) { this.title = title; }
    CopyConstructorDemo(CopyConstructorDemo other) { this.title = other.title; }
    public static void main(String[] args) {
        CopyConstructorDemo a = new CopyConstructorDemo("Original");
        CopyConstructorDemo b = new CopyConstructorDemo(a);
        System.out.println("Copied title: " + b.title);
    }
}
