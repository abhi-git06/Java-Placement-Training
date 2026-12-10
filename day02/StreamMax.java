// Maximum using streams
import java.util.Arrays;

class StreamMax {
    public static void main(String[] args) {
        int[] a = {10,20,30,40};
        int[] b = {10,10,10,10};
        int maxa = Arrays.stream(a).max().orElse(0);
        int maxb = Arrays.stream(b).max().orElse(0);
        System.out.println(maxa);
        System.out.println(maxb);
    }
}
