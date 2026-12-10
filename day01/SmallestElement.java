// Smallest element, O(n)
class SmallestElement {
    public static void main(String[] args) {
        int[] nums = {10,20,30,40,50};
        int smallest = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (smallest > nums[i]) {
                smallest = nums[i];
            }
        }
        System.out.print(smallest);
    }
}
