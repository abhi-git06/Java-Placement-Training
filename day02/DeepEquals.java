// Compare 2D arrays
import java.util.Arrays;

class DeepEquals {
    public static void main(String[] args) {
        int[][] a = {{10,20},{30,40}};
        int[][] b = {{50,60},{30,40}};
        System.out.print(Arrays.deepEquals(a, b));
    }
}
