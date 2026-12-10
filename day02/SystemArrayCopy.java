// System.arraycopy
import java.util.Arrays;

class SystemArrayCopy {
    public static void main(String[] args) {
        int[] num = {10,20,30,40,50};
        int[] b = {0,0,0,0};
        System.arraycopy(num, 1, b, 0, 2);
        System.out.println(Arrays.toString(b));
    }
}
