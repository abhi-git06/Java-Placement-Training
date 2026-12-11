// default capacity is 10 and doubles when full
import java.util.*;

class VectorCapacity {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        System.out.println(a.capacity());
        for (int i = 1; i <= 11; i++) {
            a.add(i);
        }
        System.out.println(a.size());
        System.out.println(a.capacity());
    }
}
