class Solution {

    Map<Integer, Deque<Integer>> adj = new HashMap<>();

    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Step 1: Build adjacency list and calculate degrees
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting vertex
        int start = pairs[0][0];

        for (int node : degree.keySet()) {

            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Step 3: Find Eulerian path
        dfs(start);

        // Step 4: Reverse the path
        Collections.reverse(path);

        // Step 5: Convert vertices into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int node) {

        Deque<Integer> edges = adj.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.poll();
            dfs(next);
        }
        path.add(node);
    }
}