
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        // Step 1: Build prefix sums
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // Step 2: DP array
        long[] dp = new long[n + 1];

        // Base case
        dp[n] = 0;

        // Step 3: Fill DP from right to left
        for (int l = n - 1; l >= 0; l--) {

            dp[l] = Long.MAX_VALUE;

            for (int r = l; r < n; r++) {

                long sumNums = prefixNums[r + 1];

                long sumCost = prefixCost[r + 1]
                             - prefixCost[l];

                long remainingCost = prefixCost[n]
                                   - prefixCost[l];

                long currentCost = sumNums * sumCost
                                 + (long) k * remainingCost;

                dp[l] = Math.min(dp[l],
                                 currentCost + dp[r + 1]);
            }
        }

        return dp[0];
    }
}
