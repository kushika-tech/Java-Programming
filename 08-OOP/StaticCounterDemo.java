public class StaticCounterDemo {
    static int count = 0;
    StaticCounterDemo() { count++; }
    public static void main(String[] args) {
        new StaticCounterDemo(); new StaticCounterDemo(); new StaticCounterDemo();
        System.out.println("Objects created: " + StaticCounterDemo.count);
    }
}
