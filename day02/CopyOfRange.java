// Arrays.copyOfRange
import java.util.Arrays;

class CopyOfRange {
    public static void main(String[] args) {
        int[] num = {10,20,30,40,50};
        int[] b = Arrays.copyOfRange(num, 1, 4);
        System.out.println(Arrays.toString(b));
    }
}
