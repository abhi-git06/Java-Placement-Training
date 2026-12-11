// retainAll (intersection)
import java.util.*;

class HashSetRetainAll {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.retainAll(Arrays.asList(10,30,50));
        System.out.println(a);
    }
}
