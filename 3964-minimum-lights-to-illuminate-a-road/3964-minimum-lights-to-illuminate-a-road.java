class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark coverage from existing working bulbs using a difference array.
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Scan left-to-right; place additional bulbs (radius 1) as far right as possible.
        int coverage = 0;
        int additional = 0;
        int i = 0;

        while (i < n) {
            coverage += diff[i];
            if (coverage > 0) {
                i++;
                continue;
            }

            // Position i is dark: install at j = min(n - 1, i + 1), covering [i, min(n - 1, j + 1)].
            additional++;
            int bulbPos = Math.min(n - 1, i + 1);
            int coveredEnd = Math.min(n - 1, bulbPos + 1);

            // Advance past everything illuminated by this new bulb, carrying over any diff deltas.
            int next = coveredEnd + 1;
            i++; // diff[i] was already added at the top of the outer loop
            while (i < next && i < n) {
                coverage += diff[i];
                i++;
            }
        }

        return additional;
    }
}