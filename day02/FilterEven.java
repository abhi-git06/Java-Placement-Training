// Filter even numbers
import java.util.Arrays;

class FilterEven {
    public static void main(String[] args) {
        int[] a = {1,20,3,40};
        int[] even = Arrays.stream(a).filter(x -> x % 2 == 0).toArray();
        System.out.println(Arrays.toString(even));
    }
}
