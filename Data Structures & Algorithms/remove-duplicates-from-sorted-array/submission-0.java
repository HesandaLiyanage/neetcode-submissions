class Solution {
    public int removeDuplicates(int[] nums) {
        int w = 1;   // index 0 is already unique

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[w] = nums[i];
                w++;
            }
        }

        return w;
    }
}