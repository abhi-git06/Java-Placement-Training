// retainAll
import java.util.*;

class VectorRetainAll {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.retainAll(Arrays.asList(20,30));
        System.out.println(a);
    }
}
