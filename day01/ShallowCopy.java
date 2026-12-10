// Shallow copy: new outer array, inner rows are shared
import java.util.Arrays;

class ShallowCopy {
    public static void main(String[] args) {
        int[][] a = {{10,20},{30,40}};
        int[][] b = a.clone();
        a[0][0] = 100;   // b changes too
        a[1] = new int[]{7,8};   // b does not change
        System.out.println(Arrays.deepToString(a));
        System.out.println(Arrays.deepToString(b));
    }
}
