// Average using streams
import java.util.Arrays;

class StreamAverage {
    public static void main(String[] args) {
        int[] a = {10,20,30,40};
        double avg = Arrays.stream(a).average().orElse(0);
        System.out.println(avg);
    }
}
