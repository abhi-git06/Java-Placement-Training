// Minimum using streams
import java.util.Arrays;

class StreamMin {
    public static void main(String[] args) {
        int[] a = {10,20,30,40};
        int[] b = {10,10,10,10};
        int mina = Arrays.stream(a).min().orElse(0);
        int minb = Arrays.stream(b).min().orElse(0);
        System.out.println(mina);
        System.out.println(minb);
    }
}
