class Solution {
    public int minCut(String s) {
    int n = s.length();
    int[] dp = new int[n + 1];
    dp[n] = 0;

    for(int i = n - 1; i >=0; i--){
        String temp = "";
        int minCost = Integer.MAX_VALUE;

        for(int j = i; j < n ; j++){
            temp += s.charAt(j);


            if(isPalindrome(temp)){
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

        private boolean isPalindrome(String s){
            int left = 0;
            int right = s.length() - 1;

            while(left  < right){
                if(s.charAt(left) != s.charAt(right)){
                    return false;
                }
                left++;
                right--;
            }
            return true;
        }
}