class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Method 3 : Bucket Sort method
        // create a list of groups freq, where freq[i] will store all numbers that appear exactly i times
        // for each number in freq[i], add it to list
        // once the result contains exact k numbers, return it
        // tc : O(n), sc: O(n)

        Map<Integer, Integer> count = new HashMap<>();
        List<Integer>[] freq = new List[nums.length + 1];

        for(int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }

        for(int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : count.entrySet()) {
            freq[entry.getValue()].add(entry.getKey());
        }

        int[] res = new int[k];
        int index = 0;
        for(int i = freq.length - 1; i > 0 && index < k; i--) {
            for(int n : freq[i]) {
                res[index++] = n;
                if(index == k) {
                    return res;
                }
            }
        }
        
        return res;
    }
}
