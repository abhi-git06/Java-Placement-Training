// Count even and odd numbers
class CountEvenOdd {
    public static void main(String[] args) {
        int[] nums = {10,20,83,30,79,11,40,50};
        int odd = 0, even = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}
