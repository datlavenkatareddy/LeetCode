import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give every ungrouped item (-1) its own unique group ID
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // 2. Build item-level and group-level dependency graphs
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>(totalGroups);
        int[] groupInDegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                // Item dependency: prev -> curr
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                // Group dependency: group[prev] -> group[curr]
                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        // 3. Topologically sort groups and items (convert Set graph to List graph)
        List<Integer> groupOrder = topoSort(totalGroups, toListGraph(groupGraph), groupInDegree);
        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(n, itemGraph, itemInDegree);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        // 4. Bucket sorted items by their group, then emit in group order
        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : itemOrder) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> groupItems = itemsByGroup.get(g);
            if (groupItems != null) {
                for (int item : groupItems) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(int nodeCount, List<List<Integer>> adj, int[] inDegree) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodeCount; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(nodeCount);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }

    private List<List<Integer>> toListGraph(List<Set<Integer>> setGraph) {
        List<List<Integer>> listGraph = new ArrayList<>(setGraph.size());
        for (Set<Integer> neighbors : setGraph) {
            listGraph.add(new ArrayList<>(neighbors));
        }
        return listGraph;
    }
}