// getFirst, getLast, removeFirst, removeLast
import java.util.*;

class LinkedListFirstLast {
    public static void main(String[] args) {
        LinkedList<Integer> a = new LinkedList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(4,50);
        System.out.println(a.getFirst());
        System.out.println(a.getLast());
        System.out.println(a.removeFirst());
        System.out.println(a.removeLast());
        System.out.println(a);
    }
}
