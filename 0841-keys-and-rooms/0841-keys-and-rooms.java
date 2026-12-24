class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        visited[0]=true;
        bfs(0,rooms,visited);
        for(boolean ele : visited){
            if(ele==false) return false;
        }
        return true;
    }
    public void bfs(int start,List<List<Integer>> adj,boolean[] vis){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        while(q.size()>0){
            int front = q.remove();
            for(int ele : adj.get(front)){
                if(!vis[ele]){
                    vis[ele]=true;
                    q.add(ele);
                }
            }
        }
    }
}