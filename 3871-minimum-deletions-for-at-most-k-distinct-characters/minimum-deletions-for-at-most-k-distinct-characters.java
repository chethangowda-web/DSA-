class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character , Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch , map.getOrDefault(ch , 0) + 1);
        }

        List<Integer> freq = new ArrayList<>(map.values());
        int n = freq.size();
        int ans = Integer.MAX_VALUE;

        for(int mask = 0; mask < (1 << n); mask++){
            int remaining = n;
            int deletions = 0;
            for(int i = 0; i < n; i++){
                if((mask & (1 << i)) != 0){
                    deletions += freq.get(i);
                    remaining--;
                }
            }
            if(remaining <= k){
                ans = Math.min(ans , deletions);
            }
        }
        return ans;
    }
}