class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer , Integer> map = new HashMap<>();
        int n = nums.length;
        int threshold = n / 2;

        for(int num : nums){
            int count = map.getOrDefault(num , 0) + 1;
            map.put(num , count);
        
        if(count > threshold){
            return num;
        }
    }
    return -1;
}
}
