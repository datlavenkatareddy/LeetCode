import java.util.*;

class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // Sort indices by their corresponding values in nums
        Arrays.sort(indices, (a, b) -> Integer.compare(nums[a], nums[b]));

        int[] result = new int[n];
        int groupStart = 0;

        for (int i = 1; i <= n; i++) {
            // Start a new group when we hit the end or exceed limit between consecutive sorted values
            if (i == n || nums[indices[i]] - nums[indices[i - 1]] > limit) {
                List<Integer> groupIndices = new ArrayList<>();
                for (int j = groupStart; j < i; j++) {
                    groupIndices.add(indices[j]);
                }

                // Sort original positions so smallest values go to earliest indices
                Collections.sort(groupIndices);

                for (int k = 0; k < groupIndices.size(); k++) {
                    result[groupIndices.get(k)] = nums[indices[groupStart + k]];
                }

                groupStart = i;
            }
        }

        return result;
    }
}