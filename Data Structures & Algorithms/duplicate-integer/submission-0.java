class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Boolean> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Boolean existingValue = hashMap.get(nums[i]);
            if (existingValue != null && existingValue == true) return true;
            hashMap.put(nums[i], true);
        }
        return false;
    }
}