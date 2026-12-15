class Solution {
    public void dfs(int[][] land, int i, int j, int[] bottom){
        int m = land.length;
        int n = land[0].length;

        //base conditions and already visited
        if(i < 0 || j < 0 || i >= m || j >= n || land[i][j] == 0){
            return;
        }

        //mark the cell as visited so that we dont visit again
        land[i][j] = 0;

        bottom[0] = Math.max(bottom[0], i);
        bottom[1] = Math.max(bottom[1], j);

        //down
        dfs(land, i-1, j, bottom);

        //up
        dfs(land, i+1, j, bottom);

        //right
        dfs(land, i, j+1, bottom);

        //left
        dfs(land, i, j-1, bottom);
    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        ArrayList<int[]> ans = new ArrayList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j] == 1){
                    int[] bottom = {i, j};

                    dfs(land,i,j,bottom); //explore

                    ans.add(new int[]{
                        i,j,bottom[0],bottom[1]
                    });
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}