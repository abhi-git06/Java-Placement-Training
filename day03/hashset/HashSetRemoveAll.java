// removeAll (difference)
import java.util.*;

class HashSetRemoveAll {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.removeAll(Arrays.asList(10,30));
        System.out.println(a);
    }
}
