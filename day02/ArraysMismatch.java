// Index of first difference, -1 if none
import java.util.Arrays;

class ArraysMismatch {
    public static void main(String[] args) {
        int[] num = {10,20};
        int[] b = {10,30};
        System.out.println(Arrays.mismatch(num, b));
        System.out.println(Arrays.mismatch(b, b));
    }
}
