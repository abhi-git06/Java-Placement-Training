// Deep copy: every row is copied
import java.util.Arrays;

class DeepCopy {
    public static void main(String[] args) {
        int[][] a = {{10,20},{30,40}};
        int[][] b = new int[a.length][];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i].clone();
        }
        a[0][0] = 100;   // b does not change
        System.out.println(Arrays.deepToString(a));
        System.out.println(Arrays.deepToString(b));
    }
}
