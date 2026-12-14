class Resource implements AutoCloseable {
    public void work() { System.out.println("Working..."); }
    public void close() { System.out.println("Resource closed automatically"); }
}
public class CustomOverridableCleanup {
    public static void main(String[] args) {
        try (Resource r = new Resource()) { r.work(); }
    }
}
