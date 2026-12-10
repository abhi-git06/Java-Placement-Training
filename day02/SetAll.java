// Arrays.setAll
import java.util.Arrays;

class SetAll {
    public static void main(String[] args) {
        int[] num = new int[5];
        Arrays.setAll(num, i -> (i + 1) * 10);
        System.out.println(Arrays.toString(num));
    }
}
