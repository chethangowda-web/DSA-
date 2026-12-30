class Solution {
    public int firstUniqChar(String s) {
        int[] unique = new int[26];
      
        for(char c : s.toCharArray()){
            unique[c - 'a']++;
        }
            for(int i = 0; i < s.length(); i++){
            if(unique[s.charAt(i) - 'a'] == 1){
                return i;
            }
        }
         return -1;
        
    }
   
}
