class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        // maxSuffixMatch[i] = max length of a suffix of word2 matched as a
        // subsequence within word1[i..n-1]
        int[] maxSuffixMatch = new int[n + 1];
        int w2Idx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            maxSuffixMatch[i] = maxSuffixMatch[i + 1];
            if (w2Idx >= 0 && word1.charAt(i) == word2.charAt(w2Idx)) {
                maxSuffixMatch[i]++;
                w2Idx--;
            }
        }

        int[] ans = new int[m];
        int j = 0;                 // Current index we want in word2
        boolean usedMismatch = false;

        for (int i = 0; i < n && j < m; i++) {
            int remainingAfterCurrent = m - j - 1;

            if (word1.charAt(i) == word2.charAt(j)) {
                ans[j++] = i;
            } else if (!usedMismatch && maxSuffixMatch[i + 1] >= remainingAfterCurrent) {
                // Spend our single allowed mismatch at index i
                ans[j++] = i;
                usedMismatch = true;
            }
        }

        return (j == m) ? ans : new int[0];
    }
}