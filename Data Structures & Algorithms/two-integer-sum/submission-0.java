class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> complements = new HashMap<>();
        int[] result = {0, 0};
        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (complements.containsKey(nums[i])) {
                result[0] = complements.get(nums[i]);
                result[1] = i;
                return result;
            }
            complements.put(complement, i);
        }
        return result;
    }
}
