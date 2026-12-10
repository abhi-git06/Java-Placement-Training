// Square every element
class SquareElements {
    public static void main(String[] args) {
        int[] nums = {2,5,3,8,6,9};
        int[] squares = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            squares[i] = nums[i] * nums[i];
        }
        for (int s : squares) {
            System.out.print(s + " ");
        }
    }
}
