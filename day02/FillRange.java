// Fill indices 1 to 2
import java.util.Arrays;

class FillRange {
    public static void main(String[] args) {
        int[] num = {10,20,30,40,50};
        Arrays.fill(num, 1, 3, 7);
        System.out.println(Arrays.toString(num));
    }
}
