// remove by index
import java.util.*;

class VectorRemoveIndex {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.remove(0);
        System.out.println(a);
    }
}
