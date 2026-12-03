
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create two graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build both graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                // Item-level dependency
                itemGraph[prev].add(i);
                itemIndegree[i]++;

                // Group-level dependency
                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 5: Topological sort items
        List<Integer> sortedItems =
            topoSort(itemGraph, itemIndegree, n);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Step 6: Group sorted items
        List<Integer>[] itemsInGroup = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            itemsInGroup[i] = new ArrayList<>();
        }

        for (int item : sortedItems) {
            itemsInGroup[group[item]].add(item);
        }

        // Step 7: Build final answer
        List<Integer> result = new ArrayList<>();

        for (int g : sortedGroups) {
            result.addAll(itemsInGroup[g]);
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(
        List<Integer>[] graph,
        int[] indegree,
        int size
    ) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int neighbor : graph[node]) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
}
