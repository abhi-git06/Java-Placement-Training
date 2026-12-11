// first position, -1 if absent
import java.util.*;

class ArrayListIndexOf {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(20);
        System.out.println(a.indexOf(20));
        System.out.println(a.indexOf(99));
    }
}
