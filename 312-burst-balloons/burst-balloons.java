class Solution {
    public int maxCoins(int[] nums) {
       int n = nums.length;
       int[] arr = new int[n + 2];
       arr[0] = 1;
       arr[n + 1] = 1;

       for(int i = 0; i < n; i++){
        arr[i + 1] = nums[i];
       }

       int[][] dp = new int[n + 2][n + 2];
       for(int[] row : dp){
        Arrays.fill(row , -1);
       }
       return solve(1 , n , arr , dp);

    }
    int solve(int i , int j , int[] arr , int[][] dp){
        if(i > j) return 0;
        if(dp[i][j] != -1){
            return dp[i][j];
        }

        int maxi = 0;

        for(int k = i; k <= j; k++){
            int coins = solve(i , k - 1 , arr , dp) + solve(k + 1 , j , arr , dp) + 
            arr[i - 1] * arr[k] * arr[j + 1];

             maxi = Math.max(maxi , coins);
        }
         return dp[i][j] = maxi;
       
    }

   
}
