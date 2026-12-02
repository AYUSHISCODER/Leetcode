class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int n=isConnected.length;
        int vis[]=new int[n];
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
    for(int j=0;j<n;j++){
        if(isConnected[i][j]==1 && i!=j){
            adj.get(i).add(j);
        }
    }
}
        int count=0;
        for(int i=0;i<n;i++){
            if(vis[i]!=1){
                count++;
                dfs(adj,i,vis);
            }
        }
        return count;
    }
    public void dfs(ArrayList<ArrayList<Integer>> adj,int src,int vis[]){
        vis[src]=1;
        for(int i=0;i<adj.get(src).size();i++){
            int node=adj.get(src).get(i);
            if(vis[node]!=1){
                dfs(adj,node,vis);
            }
        }
    }

}