// binarySearch needs a sorted array
import java.util.Arrays;

class BinarySearch {
    public static void main(String[] args) {
        int[] num = {50,30,10,20,40};
        Arrays.sort(num);
        int index = Arrays.binarySearch(num, 20);
        System.out.println(index);
    }
}
