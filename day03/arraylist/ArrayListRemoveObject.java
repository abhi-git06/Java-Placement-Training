// remove by value
import java.util.*;

class ArrayListRemoveObject {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.remove(Integer.valueOf(20));
        System.out.println(a);
    }
}
