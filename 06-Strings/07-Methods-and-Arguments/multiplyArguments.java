public class multiplyArguments {
    public static void main(String[] args) {
        if (args.length < 2) { System.out.println("Pass at least two numbers"); return; }
        double prod = 1;
        for (String a : args) prod *= Double.parseDouble(a);
        System.out.println("Product: " + prod);
    }
}
