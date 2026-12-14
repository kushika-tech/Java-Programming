public class AverageArguments {
    public static void main(String[] args) {
        if (args.length == 0) { System.out.println("Pass numbers as CLI args"); return; }
        double sum = 0;
        for (String a : args) sum += Double.parseDouble(a);
        System.out.println("Average: " + (sum / args.length));
    }
}
