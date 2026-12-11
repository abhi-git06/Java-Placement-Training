// set(index, value)
import java.util.*;

class ArrayListSet {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.set(1,15);
        System.out.println(a);
    }
}
