class Solution {
    public int minCut(String s) {
    int n = s.length();
    int[] dp = new int[n + 1];
    dp[n] = 0;

    for(int i = n - 1; i >=0; i--){
        int minCost = Integer.MAX_VALUE;

        for(int j = i; j < n ; j++){
        
            if(isPalindrome(s , i , j)){
                int cost;

                if(j == n - 1){
                    cost = 0;
                }else{
                    cost = 1 + dp[j + 1];
                }

                minCost = Math.min(minCost , cost);
            }
        }
        dp[i] = minCost;
    }
    return dp[0];
    }

        private boolean isPalindrome(String s , int i , int j){

            while(i < j){
                if(s.charAt(i) != s.charAt(j)){
                    return false;
                }
                i++;
                j--;
            }
            return true;
        }
}