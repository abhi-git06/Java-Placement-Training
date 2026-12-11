// addAll
import java.util.*;

class LinkedListAddAll {
    public static void main(String[] args) {
        LinkedList<Integer> a = new LinkedList<>();
        a.add(10);
        a.add(20);
        a.addAll(Arrays.asList(30,40));
        System.out.println(a);
    }
}
