interface Printable { void print(); }
interface Scannable { void scan(); }
public class MultipleInterfacesDemo implements Printable, Scannable {
    public void print() { System.out.println("Printing document..."); }
    public void scan() { System.out.println("Scanning document..."); }
    public static void main(String[] args) {
        MultipleInterfacesDemo m = new MultipleInterfacesDemo();
        m.print(); m.scan();
    }
}
