class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int minVal = Integer.MAX_VALUE;
        int maxVal = Integer.MIN_VALUE;
        
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            minVal = Math.min(minVal, num);
            maxVal = Math.max(maxVal, num);
            numSet.add(num);
        }
        
        // Step 2: Iterate through the entire range from minVal to maxVal
        List<Integer> missingElements = new ArrayList<>();
        for (int i = minVal; i <= maxVal; i++) {
            // If an integer in the range is not present in the set, it's missing
            if (!numSet.contains(i)) {
                missingElements.add(i);
            }
        }
        
        // Step 3: Return the sorted list of missing elements
        Collections.sort(missingElements);
        return missingElements;
    }
}