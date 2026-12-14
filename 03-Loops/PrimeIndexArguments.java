public class PrimeIndexArguments {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) if (n % i == 0) return false;
        return true;
    }
    public static void main(String[] args) {
        for (int i = 0; i < args.length; i++) {
            if (isPrime(i)) System.out.println("Prime index " + i + ": " + args[i]);
        }
    }
}
