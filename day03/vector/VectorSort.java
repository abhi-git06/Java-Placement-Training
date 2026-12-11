// sort(null) is ascending order
import java.util.*;

class VectorSort {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(40);
        a.add(10);
        a.add(30);
        a.add(20);
        a.sort(null);
        System.out.println(a);
    }
}
