public class CommandLineCalculator {
    public static void main(String[] args) {
        if (args.length < 3) { System.out.println("Usage: java CommandLineCalculator 10 + 5"); return; }
        double a = Double.parseDouble(args[0]), b = Double.parseDouble(args[2]);
        switch (args[1]) {
            case "+" -> System.out.println(a + b);
            case "-" -> System.out.println(a - b);
            case "*" -> System.out.println(a * b);
            case "/" -> System.out.println(a / b);
        }
    }
}
