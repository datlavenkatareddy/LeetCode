class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // Offset diff by 1000 so indices stay non-negative (max consecutive digits <= 3).
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        int offset = diff + 1000;
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // 1. Expand a numeric run in s1 (adds to diff because s1 gains wildcards).
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Expand a numeric run in s2 (subtracts from diff because s2 gains wildcards).
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. Both are letters (or one ended while the other still has a diff).
        else {
            if (diff == 0) {
                if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                    ans = dfs(s1, s2, i + 1, j + 1, 0);
                }
            } else if (diff > 0) {
                // s1 is ahead by `diff` chars; consume one letter from s2.
                if (j < m) {
                    ans = dfs(s1, s2, i, j + 1, diff - 1);
                }
            } else {
                // s2 is ahead by `-diff` chars; consume one letter from s1.
                if (i < n) {
                    ans = dfs(s1, s2, i + 1, j, diff + 1);
                }
            }
        }

        return memo[i][j][offset] = ans;
    }
}