class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>(nums.length);
        
        // Store each number's initial index
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }
        
        // Process each replacement in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = pos.remove(oldVal);
            nums[idx] = newVal;
            pos.put(newVal, idx);
        }
        
        return nums;
    }
}