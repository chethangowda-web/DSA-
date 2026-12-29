
class Solution {
public:
    int maxProfit(int n, vector<vector<int>>& edges, vector<int>& score) {

        int total = 1 << n;

        vector<int> need(n, 0);

        // Store prerequisites for every node
        for (auto &e : edges) {
            int u = e[0];
            int v = e[1];

            need[v] |= (1 << u);
        }

        // DP over all subsets
        vector<long long> dp(total, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1)
                continue;

            int position = __builtin_popcount(mask) + 1;

            // Try to add every unprocessed node
            for (int v = 0; v < n; v++) {

                // Already processed
                if (mask & (1 << v))
                    continue;

                // Check whether all prerequisites are completed
                if ((mask & need[v]) == need[v]) {

                    int newMask = mask | (1 << v);

                    long long profit =
                        dp[mask] + 1LL * score[v] * position;

                    dp[newMask] = max(dp[newMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
};
