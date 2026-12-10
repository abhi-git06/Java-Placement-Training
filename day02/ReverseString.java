// Two pointers on a char array
class ReverseString {
    public static void main(String[] args) {
        char[] s = "Hello".toCharArray();
        int l = 0, r = s.length - 1;
        while (l < r) {
            char temp = s[l];
            s[l++] = s[r];
            s[r--] = temp;
        }
        System.out.println(new String(s));
    }
}
