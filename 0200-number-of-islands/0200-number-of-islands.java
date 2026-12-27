class Solution {
    public void bfs(int row, int col, char[][] grid, int[][] vis){
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{row, col});
        vis[row][col] = 1;

        while(!q.isEmpty()){
            int[] cell = q.poll();

            int r = cell[0];
            int c = cell[1];

            int[] delRow = {-1, 0, 1, 0};
            int[] delCol = {0, 1, 0, -1};

            for(int i = 0; i < 4; i++) {
                int newRow = r + delRow[i];
                int newCol = c + delCol[i];

                if(newRow >= 0 && newRow < m &&
                newCol >= 0 && newCol < n &&
                grid[newRow][newCol] == '1' &&
                vis[newRow][newCol] == 0) {

                    vis[newRow][newCol] = 1;
                    q.offer(new int[]{newRow, newCol});
                }
            }
        }
    }

    public void dfs(int row, int col, char[][] grid, int[][] vis){
        int m = grid.length;
        int n = grid[0].length;
        vis[row][col] = 1;

        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};

        for(int i = 0; i < 4; i++) {
            int newRow = row + delRow[i];
            int newCol = col + delCol[i];

            if(newRow >= 0 && newRow < m &&
            newCol >= 0 && newCol < n &&
            grid[newRow][newCol] == '1' &&
            vis[newRow][newCol] == 0) {

                dfs(newRow, newCol, grid, vis);
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] vis = new int[m][n];
        int count = 0;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j] == 0 && grid[i][j] == '1'){
                    count++;
                    dfs(i,j,grid,vis);
                }
            }
        }
        return count;
    }   
}