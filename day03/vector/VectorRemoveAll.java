// removeAll
import java.util.*;

class VectorRemoveAll {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.removeAll(Arrays.asList(10,30));
        System.out.println(a);
    }
}
