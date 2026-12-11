// add(index, value)
import java.util.*;

class LinkedListAddAtIndex {
    public static void main(String[] args) {
        LinkedList<Integer> a = new LinkedList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(4,50);
        System.out.println(a);
    }
}
