public class add3 {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Enter two numbers: ");
        } else {
            int var1 = Integer.parseInt(args[0]);
            int var2 = Integer.parseInt(args[1]);
            System.out.println("sum = " + (var1 + var2));
        }
    }
}
