import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>(); // outDegree - inDegree

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            balance.put(u, balance.getOrDefault(u, 0) + 1);
            balance.put(v, balance.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        List<int[]> result = new ArrayList<>(pairs.length);
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        // Iterative Hierholzer's algorithm to avoid deep recursion on N = 10^5
        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> neighbors = adj.get(u);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.removeFirst());
            } else {
                int end = stack.pop();
                if (!stack.isEmpty()) {
                    result.add(new int[]{stack.peek(), end});
                }
            }
        }

        Collections.reverse(result);
        return result.toArray(new int[pairs.length][2]);
    }
}