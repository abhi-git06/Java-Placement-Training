// lastIndexOf
import java.util.*;

class LinkedListLastIndexOf {
    public static void main(String[] args) {
        LinkedList<Integer> a = new LinkedList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(20);
        System.out.println(a.lastIndexOf(20));
    }
}
