class Solution {
    public int[] twoSum(int[] nums, int target) {
        int l = 0, r = nums.length - 1;

        while(l < r) {
            int curSum = nums[l] + nums[r];
            if(curSum > target) {
                r -= 1;
            } else if(curSum < target) {
                l += 1;
            }
            else {
                return new int[]{l + 1, r + 1};
            }
        }
        return new int[]{};
    }
}
