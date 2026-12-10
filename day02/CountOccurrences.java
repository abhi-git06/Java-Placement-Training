// Count how often a target appears
import java.util.Arrays;

class CountOccurrences {
    public static void main(String[] args) {
        int[] a = {1,20,3,40,3,20,3};
        int target = 3;
        int c = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) c++;
        }
        System.out.println(c);
        System.out.println("Using Builtin function: " + Arrays.stream(a).filter(i -> i == target).count());
    }
}
