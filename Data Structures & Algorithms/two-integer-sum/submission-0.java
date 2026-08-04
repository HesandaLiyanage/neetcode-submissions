class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer, Integer> map = new HashMap<Integer, Integer> () ;
        int k = 0 ;
        for (int i = 0 ; i < nums.length ; i++ ) {
            k  = target  - nums[i] ;
            if (!map.containsKey(k)) { 
                map.put(nums[i] , i);
            } else  { 
                int[] result = {map.get(k), i};
                return result;
            }
            
        }
        int[] none = {};
        return none;
        
    }
}
