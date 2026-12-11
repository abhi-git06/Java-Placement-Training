// set(index, value)
import java.util.*;

class VectorSet {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.set(1,25);
        System.out.println(a);
    }
}
