// Largest element, O(n)
class LargestElement {
    public static void main(String[] args) {
        int[] nums = {10,20,30,40,50};
        int largest = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (largest < nums[i]) {
                largest = nums[i];
            }
        }
        System.out.print(largest);
    }
}
