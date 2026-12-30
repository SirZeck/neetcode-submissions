class Solution {
    public int longestConsecutive(int[] nums) {
        //if(nums.length == 0) return 0;
        Set<Integer> hs = new HashSet<>();
        //add the nums in hashset
        for(int num : nums) {
            hs.add(num);
        }
        //if hs.contains(nums[i] - 1)
        //init sq = 0;
        //while(hs.contains(nums[i] + i)) sq++;
        //res = max(res, sq);

        int res = 0;
        for(int num : hs) {
            if(!hs.contains(num - 1)) {
                int length = 1;
                while(hs.contains(num + length)) {
                    length++;
                    
                }
                res = Math.max(res, length);
            }
        }

        return res;
    }
}
