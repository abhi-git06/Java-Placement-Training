// retainAll
import java.util.*;

class ArrayListRetainAll {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.retainAll(Arrays.asList(20,30));
        System.out.println(a);
    }
}
