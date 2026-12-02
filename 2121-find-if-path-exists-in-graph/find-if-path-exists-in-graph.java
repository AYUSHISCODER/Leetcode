class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int x=edges[i][0];
            int y=edges[i][1];

            adj.get(x).add(y);
            adj.get(y).add(x);
        }
        int vis[]=new int[n+1];
       dfs(adj,vis,source);
       if(vis[destination]==1){
        return true;
       }
       else{
        return false;
       }
    }
    public void dfs(ArrayList<ArrayList<Integer>> adj,int vis[],int source){
      vis[source]=1;
      for(int i=0;i<adj.get(source).size();i++){
        int node=adj.get(source).get(i);
        if(vis[node]!=1){
            dfs(adj,vis,node);
        }
      }
    }

}