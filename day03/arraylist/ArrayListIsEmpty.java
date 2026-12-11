// isEmpty
import java.util.*;

class ArrayListIsEmpty {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        System.out.println(a.isEmpty());
        a.add(10);
        System.out.println(a.isEmpty());
    }
}
