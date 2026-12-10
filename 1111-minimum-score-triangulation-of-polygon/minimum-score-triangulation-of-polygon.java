class Solution {
    public int minScoreTriangulation(int[] values) {
        int n = values.length;
        int[][] dp = new int[n][n];

        for(int[] row : dp){
            Arrays.fill(row , -1);
        }
        return solve(values , 0 , n - 1 , dp);
    }
        static int solve(int[]values , int i , int j , int[][]dp){
            if(i == j){
                return 0;
            }
            if(j - i < 2){
                return 0;
            }

            if(dp[i][j] != -1){
                return dp[i][j];
            }

            int minScore = Integer.MAX_VALUE;

            for(int k = i + 1; k < j; k++){
                int min = solve(values , i , k , dp ) + 
                          solve(values , k  , j , dp) + 
                         values[i] * values[k] * values[j];

                minScore = Math.min(minScore , min);
            }

            return dp[i][j] = minScore;
        }
    }