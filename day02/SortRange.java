// Sort indices 1 to 3
import java.util.Arrays;

class SortRange {
    public static void main(String[] args) {
        int[] num = {50,30,10,20,40};
        Arrays.sort(num, 1, 4);
        System.out.println(Arrays.toString(num));
    }
}
