// addAll
import java.util.*;

class VectorAddAll {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.addAll(Arrays.asList(30,40));
        System.out.println(a);
    }
}
