class Solution {
    public int findCenter(int[][] edges) {
        int u0 = edges[0][0];
        int v0 = edges[0][1];
        int u1 = edges[1][0];
        int v1 = edges[1][1];

        if (u0 == u1 || u0 == v1){
            return u0;
        }

    return v0;
    }
}