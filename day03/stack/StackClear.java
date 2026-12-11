// clear
import java.util.*;

class StackClear {
    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        a.push(10);
        a.push(20);
        a.push(30);
        a.push(40);
        a.clear();
        System.out.println(a);
    }
}
