// clear
import java.util.*;

class ArrayListClear {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(10);
        a.clear();
        System.out.println(a);
    }
}
