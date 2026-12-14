public class VarargsSum {
    static int sumAll(int... nums) {
        int sum = 0;
        for (int n : nums) sum += n;
        return sum;
    }
    public static void main(String[] args) {
        System.out.println("Sum: " + sumAll(10, 20, 30, 40));
    }
}
