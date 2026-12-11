// clear
import java.util.*;

class HashSetClear {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.clear();
        System.out.println(a);
    }
}
