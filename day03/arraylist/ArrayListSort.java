// sort(null) is ascending order
import java.util.*;

class ArrayListSort {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(10);
        a.sort(null);
        System.out.println(a);
    }
}
