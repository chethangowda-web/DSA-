class Solution {

    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);
            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;
            for (int[] restriction : restrictions) {

                int x = restriction[0];
                int y = restriction[1];

                int rootX = find(x);
                int rootY = find(y);

                if ((rootU == rootX && rootV == rootY) ||
                    (rootU == rootY && rootV == rootX)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[rootU] = rootV;
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}