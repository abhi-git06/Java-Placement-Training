// removeAll
import java.util.*;

class ArrayListRemoveAll {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(10);
        a.removeAll(Arrays.asList(10));
        System.out.println(a);
    }
}
