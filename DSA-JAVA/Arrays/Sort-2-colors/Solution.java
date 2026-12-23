
class Solution {

    public static void sortTwoColor(int[] nums) {
        int i = 0;
        int j = nums.length - 1;

        while (i < j) {
            if (nums[i] == 0) {
                i++;
            } else {
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 1, 0, 1, 0, 1, 1};

        System.out.println("Before sorting:");
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }

        sortTwoColor(nums);

        System.out.println("\nAfter sorting:");
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
