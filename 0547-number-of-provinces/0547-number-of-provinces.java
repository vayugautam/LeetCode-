class Solution {
    public int findCircleNum(int[][] adj) {
        int n = adj.length;
        int count=0;
        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i]) {
                dfs(i,visited,adj);
                count++;
            }
        }
        return count;
    }
    public void dfs(int i,boolean[] vis,int[][] adj){
        int n = adj.length;
        vis[i]=true;
        for(int j=0;j<n;j++){
            if(adj[i][j]==1 && vis[j]!=true){
                dfs(j,vis,adj);
            }
        }
    }
    
    public void bfs(int i,boolean[] vis,int[][] adj){
        int n = adj.length;
        vis[i]=true;
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while(q.size()>0){
            int front=q.remove();
            for(int j=0;j<n;j++){
                if(adj[front][j]==1 && vis[j]!=true){
                    q.add(j);
                    vis[j]=true;
                }
            }
        }
    }
}