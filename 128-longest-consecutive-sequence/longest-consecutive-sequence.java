class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        Set<Integer> numset = new HashSet<>();

        for(int num : nums){
            numset.add(num);
        }

        int longestStreak = 0;
        for(int num : numset){
            if(!numset.contains(num - 1)){
                int currentNum = num;
                int currentStreak = 1;

                while(numset.contains(currentNum + 1)){
                    currentNum++;
                    currentStreak++;
                }

                longestStreak = Math.max(longestStreak , currentStreak);
            }
        }
        return longestStreak;
    }
}