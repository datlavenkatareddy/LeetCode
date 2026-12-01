class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int n = seq.length();
        int[] ans = new int[n];
        int depth = 0;

        for(int i = 0; i < n; i++){
            char c = seq.charAt(i);
            if (c == '('){
                depth++;
                ans[i] = depth % 2 == 1 ? 0 : 1;
            } else {
                ans[i] = depth % 2 == 1 ? 0 : 1;
                depth--;
            }
        }

        return ans;
    }
}