// 1-based position from the top, -1 if absent
import java.util.*;

class StackSearch {
    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        a.push(10);
        a.push(20);
        a.push(30);
        a.push(40);
        System.out.println(a.search(40));
        System.out.println(a.search(10));
        System.out.println(a.search(99));
    }
}
