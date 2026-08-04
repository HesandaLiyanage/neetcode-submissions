// class Solution {
//     public int[] twoSum(int[] nums, int target) {
        
//     }
// }

class Solution {
    public int[] twoSum( int[] nums, int target) {
        int k;
        HashMap<Integer , Integer> map = new HashMap<> ();
        for (int i = 0 ; i < nums.length ; i++) {
            k = target - nums[i];
            if (map.containsKey(k)) {
                return new int[] {map.get(k) , i};
            }
            map.put(nums[i], i);
        }
        return null;
    }
}