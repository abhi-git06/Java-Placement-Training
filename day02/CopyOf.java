// Arrays.copyOf
import java.util.Arrays;

class CopyOf {
    public static void main(String[] args) {
        int[] num = {10,20,30};
        int[] b = Arrays.copyOf(num, 5);
        System.out.println(Arrays.toString(b));
    }
}
