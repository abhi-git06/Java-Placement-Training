// duplicates are ignored
import java.util.*;

class HashSetSize {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(10);
        System.out.println(a.size());
    }
}
