class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mapSums = new HashMap<>();
        for(int i = 0 ;i<nums.length;i++){
            int complement = target-nums[i];
            if(mapSums.containsKey(complement)){
                return new int[] {mapSums.get(complement), i};
            }
            mapSums.put(nums[i], i);
            // for(int j=0;j<nums.length;j++){
            //     if(nums[i]+nums[j] == target)
            //         return new int[] {i,j};
            // }

        }
        return new int[] {-1,-1};
    }
}
