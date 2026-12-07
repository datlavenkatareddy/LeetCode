class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket placed at i - 1
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Greedily place a bucket to the right if possible
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    // Otherwise place it to the left
                    arr[i - 1] = 'B';
                    buckets++;
                } else {
                    // No empty spot on either side
                    return -1;
                }
            }
        }

        return buckets;
    }
}