// remove by index
import java.util.*;

class ArrayListRemoveIndex {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.remove(0);
        System.out.println(a);
    }
}
