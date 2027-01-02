class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;   // room is empty
            }

            if (num == candidate) {
                count++;           // one more supporter
            } else {
                count--;           // cancel one out
            }
        }

        return candidate;
    }
}