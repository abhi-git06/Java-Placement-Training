// remove
import java.util.*;

class HashSetRemove {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        System.out.println(a.remove(20));
        System.out.println(a);
    }
}
