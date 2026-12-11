// add(index, value)
import java.util.*;

class VectorAddAtIndex {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(4,50);
        System.out.println(a);
    }
}
