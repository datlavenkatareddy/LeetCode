class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long total = 0;
        long cur = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            cur += i - last[c];
            total += cur;
            last[c] = i;
        }

        return total;
    }
}