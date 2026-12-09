class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // ASCII covers digits ('0'-'9'), uppercase ('A'-'Z'), and lowercase ('a'-'z').
        boolean[][] canMap = new boolean[128][128];
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        for (int start = 0; start <= n - m; start++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char target = s.charAt(start + j);
                char original = sub.charAt(j);
                if (original != target && !canMap[original][target]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}