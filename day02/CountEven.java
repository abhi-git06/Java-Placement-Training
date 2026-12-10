// Count even numbers
import java.util.Arrays;

class CountEven {
    public static void main(String[] args) {
        int[] a = {1,20,3,40};
        long even = Arrays.stream(a).filter(x -> x % 2 == 0).count();
        System.out.println(even);
    }
}
