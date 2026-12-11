// removeAll
import java.util.*;

class LinkedListRemoveAll {
    public static void main(String[] args) {
        LinkedList<Integer> a = new LinkedList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.removeAll(Arrays.asList(10,30));
        System.out.println(a);
    }
}
