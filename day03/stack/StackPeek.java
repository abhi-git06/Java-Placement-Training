// peek returns the top without removing it
import java.util.*;

class StackPeek {
    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        a.push(10);
        a.push(20);
        a.push(30);
        a.push(40);
        System.out.println(a.peek());
        System.out.println(a);
    }
}
