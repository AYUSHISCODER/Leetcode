class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        int vis[]=new int[n];
        dfs(rooms,vis,0);
        for(int i=0;i<n;i++){
            if(vis[i]==0){
                return false;
            }
        }
        return true;
    }
    public void dfs(List<List<Integer>> rooms,int vis[],int src){
         vis[src]=1;

         for(int i=0;i<rooms.get(src).size();i++){
            int node=rooms.get(src).get(i);
            if(vis[node]!=1){
                dfs(rooms,vis,node);
            }

         }
    }
}