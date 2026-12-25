class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length,n=grid[0].length;
        int count=0;
        boolean[][] vis = new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && vis[i][j]==false){
                    dfs(i,j,grid,vis);
                    count++;
                }
            }
        }
        return count;
    }
    //dfs
    public void dfs(int i, int j, char[][] grid, boolean[][] vis) {
    int m = grid.length, n = grid[0].length;

    vis[i][j] = true;

    // Down
    if(i < m-1 && grid[i+1][j] == '1' && !vis[i+1][j])
        dfs(i+1, j, grid, vis);

    // Up
    if(i > 0 && grid[i-1][j] == '1' && !vis[i-1][j])
        dfs(i-1, j, grid, vis);

    // Right
    if(j < n-1 && grid[i][j+1] == '1' && !vis[i][j+1])
        dfs(i, j+1, grid, vis);

    // Left
    if(j > 0 && grid[i][j-1] == '1' && !vis[i][j-1])
        dfs(i, j-1, grid, vis);
    }
    //bfs
    class Pair{
        int row;
        int col;
        Pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public void bfs(int i,int j,char[][] grid,boolean[][] vis){
        int m = grid.length,n=grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(i,j));
        while(q.size()>0){
            Pair front = q.remove();
            int row = front.row;
            int col = front.col;
            //up
            if(row>0){
                if(vis[row-1][col]==false && grid[row-1][col]=='1'){
                    vis[row-1][col]=true;
                    q.add(new Pair(row-1,col));
                }
            }
            //down
            if(row<m-1){
                if(vis[row+1][col]==false && grid[row+1][col]=='1'){
                    vis[row+1][col]=true;
                    q.add(new Pair(row+1,col));
                }
            }
            //right
            if(col<n-1){
                if(vis[row][col+1]==false && grid[row][col+1]=='1'){
                    vis[row][col+1]=true;
                    q.add(new Pair(row,col+1));
                }
            }
            //left
            if(col>0){
                if(vis[row][col-1]==false && grid[row][col-1]=='1'){
                    vis[row][col-1]=true;
                    q.add(new Pair(row,col-1));
                }
            }
        }
    }
}