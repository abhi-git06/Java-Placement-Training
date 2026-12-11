// addAll
import java.util.*;

class ArrayListAddAll {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.addAll(Arrays.asList(30,40));
        System.out.println(a);
    }
}
