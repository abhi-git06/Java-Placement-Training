// addAll (union) and add(null); order is not guaranteed
import java.util.*;

class HashSetAddAll {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        HashSet<Integer> b = new HashSet<>();
        b.add(5);
        b.add(15);
        b.add(10);
        System.out.println(a);
        System.out.println(b);
        a.addAll(b);
        System.out.println(a);
        a.add(null);
        System.out.println(a);
    }
}
