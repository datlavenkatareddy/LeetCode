class Solution {
    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int pu = find(requests[i][0]);
            int pv = find(requests[i][1]);

            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean canBeFriends = true;
            for (int[] res : restrictions) {
                int px = find(res[0]);
                int py = find(res[1]);

                if ((pu == px && pv == py) || (pu == py && pv == px)) {
                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                parent[pu] = pv;
                result[i] = true;
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}