class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for(int sum : nums){
            total += sum;
        }
        long leftSum = 0;
        long MinDiff = Integer.MAX_VALUE;
        int answer = 0;
        for(int i = 0; i < n; i++){
            leftSum += nums[i];
            long rightSum = total - leftSum;
            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;
            if(i != n - 1){
            rightAvg = rightSum / (n - i - 1);
            }

        long Diff = Math.abs(leftAvg - rightAvg);
        if(Diff < MinDiff){
            MinDiff = Diff;
            answer = i; 
        }
    }
    return answer;
}
}