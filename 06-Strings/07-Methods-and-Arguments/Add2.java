public class Add2 {
    public static void main(String[] args) {
        if (args.length < 2) { System.out.println("Enter two numbers as CLI args"); return; }
        int a = Integer.parseInt(args[0]), b = Integer.parseInt(args[1]);
        System.out.println("sum = " + (a + b));
    }
}
