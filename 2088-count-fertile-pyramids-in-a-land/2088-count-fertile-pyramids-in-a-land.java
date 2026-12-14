class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Pyramids with apex at (r, c), expanding downward into rows r+1, r+2, ...
        int[][] down = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    down[r][c] = 0;
                } else if (r == m - 1 || c == 0 || c == n - 1) {
                    down[r][c] = 1;
                } else {
                    int sub = Math.min(
                        down[r + 1][c],
                        Math.min(down[r + 1][c - 1], down[r + 1][c + 1])
                    );
                    down[r][c] = 1 + sub;
                }

                // Height >= 2 means at least 2 rows (and > 1 fertile cell)
                if (down[r][c] > 1) {
                    total += down[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids with apex at (r, c), expanding upward into rows r-1, r-2, ...
        int[][] up = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    up[r][c] = 0;
                } else if (r == 0 || c == 0 || c == n - 1) {
                    up[r][c] = 1;
                } else {
                    int sub = Math.min(
                        up[r - 1][c],
                        Math.min(up[r - 1][c - 1], up[r - 1][c + 1])
                    );
                    up[r][c] = 1 + sub;
                }

                if (up[r][c] > 1) {
                    total += up[r][c] - 1;
                }
            }
        }

        return total;
    }
}