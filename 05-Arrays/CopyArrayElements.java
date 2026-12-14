import java.util.Arrays;
public class CopyArrayElements {
    public static void main(String[] args) {
        int[] src = {10, 20, 30};
        int[] dest = new int[src.length];
        for (int i = 0; i < src.length; i++) dest[i] = src[i];
        System.out.println("Copied: " + Arrays.toString(dest));
    }
}
