// removeElement removes by value
import java.util.*;

class VectorRemoveElement {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.removeElement(20);
        System.out.println(a);
    }
}
