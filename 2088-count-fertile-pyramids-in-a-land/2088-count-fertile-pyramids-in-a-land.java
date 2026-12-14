class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;
        int[][] dp = new int[m][n];

        //step 1-> copy the original grid
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j] = grid[i][j];
            }
        }

        //count normal pyramids bottom up
        for(int i=m-2;i >= 0;i--){
            for(int j=1;j<n-1;j++){
                if(dp[i][j] == 1){
                    dp[i][j] = 1 + Math.min(dp[i+1][j], Math.min(dp[i+1][j-1], dp[i+1][j+1]));

                    ans+= dp[i][j]-1;
                }
            }
        }

        //reset dp
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j] = grid[i][j];
            }
        }


        //count inverse pyramids top down
        for(int i=1;i<m;i++){
            for(int j=1;j<n-1;j++){
                if(dp[i][j] == 1){
                    dp[i][j] = 1 + Math.min(dp[i-1][j], Math.min(dp[i-1][j-1], dp[i-1][j+1]));

                    ans+= dp[i][j]-1;
                }
            }
        }
        return ans;
    }
}