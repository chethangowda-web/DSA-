class Solution {

    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp , -1);
        return solve(0 , arr , k , dp);
    }

    private int solve(int i, int[] arr, int k , int[]dp) {

        int n = arr.length;

        if (i == n) {
            return 0;
        }
        if(dp[i] != -1){
            return dp[i];
        }

        int maxElement = 0;
        int maxAns = 0;

        for (int j = i; j < Math.min(i + k, n); j++) {

            maxElement = Math.max(maxElement, arr[j]);

            int length = j - i + 1;

            int sum = maxElement * length + solve(j + 1, arr, k , dp);

            maxAns = Math.max(maxAns, sum);
        }
        dp[i] = maxAns;
        return dp[i];
    }
}