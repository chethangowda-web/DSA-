class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int count = 0;
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                count++;
                dfs(i , isConnected  , visited);
            }
        }
        return count;
    }

    public void dfs(int node , int[][] isConnected , boolean[] visited){
        visited[node] = true;
        int n = isConnected.length;
        for(int j = 0; j < n; j++){
            if(isConnected[j][node] == 1 && !visited[j]){
                dfs(j , isConnected , visited);
            }
        }
    }
}