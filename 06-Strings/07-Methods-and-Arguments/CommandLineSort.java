import java.util.Arrays;
public class CommandLineSort {
    public static void main(String[] args) {
        int[] nums = new int[args.length];
        for (int i = 0; i < args.length; i++) nums[i] = Integer.parseInt(args[i]);
        Arrays.sort(nums);
        System.out.println("Sorted CLI args: " + Arrays.toString(nums));
    }
}
