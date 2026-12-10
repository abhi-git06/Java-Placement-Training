// Arrays.compare
import java.util.Arrays;

class ArraysCompare {
    public static void main(String[] args) {
        int[] num = {10,20};
        int[] b = {10,30};
        System.out.println(Arrays.compare(num, b));
        System.out.println(Arrays.compare(b, num));
        System.out.println(Arrays.compare(b, b));
    }
}
