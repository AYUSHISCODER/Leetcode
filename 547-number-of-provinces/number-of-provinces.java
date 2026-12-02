class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        int vis[]=new int[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(vis[i]!=1){
                count++;
                dfs(isConnected,vis,i);
            }

        }
        return count;
        
        
            }
            public void dfs(int[][] isConnected,int vis[],int src){
                vis[src]=1;
                for(int i=0;i<isConnected.length;i++){
                    

                    if(isConnected[src][i]==1 && vis[i]!=1){
                        dfs(isConnected,vis,i);
                    }
                }

            }
}