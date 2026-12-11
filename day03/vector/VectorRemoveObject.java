// remove by value
import java.util.*;

class VectorRemoveObject {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.remove(Integer.valueOf(20));
        System.out.println(a);
    }
}
