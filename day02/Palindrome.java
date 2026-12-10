// Reverse a copy, then compare with the original
class Palindrome {
    public static void main(String[] args) {
        String word = "madam";
        char[] s = word.toCharArray();
        int l = 0, r = s.length - 1;
        while (l < r) {
            char temp = s[l];
            s[l++] = s[r];
            s[r--] = temp;
        }
        if (word.equals(new String(s))) {
            System.out.print("Palindrome");
        } else {
            System.out.print("Not a Palindrome");
        }
    }
}
