class Solution {
    public int getMoneyAmount(int n) {
       int[][] dp = new int[n+1][n+1];
       for(int[] row : dp){
        Arrays.fill(row , -1);
       }
       return solve(n , 1 , n , dp);
    }
    static int solve(int n , int i , int j , int[][] dp){
        if(i >= j){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int minCost = Integer.MAX_VALUE;
        for(int k = i; k <= j; k++){
            int cost = k + Math.max(
                solve(n , i , k - 1 , dp) ,
                solve(n , k + 1 , j , dp)
            );

            minCost = Math.min(minCost , cost);
            if(k >= minCost){
                break;
            }
        }
        return dp[i][j] = minCost;
    }
}