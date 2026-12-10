// Print array in reverse
class PrintReverse {
    public static void main(String[] args) {
        int[] num = {10,20,30,40};
        for (int i = num.length - 1; i >= 0; i--) {
            System.out.print(num[i] + " ");
        }
    }
}
