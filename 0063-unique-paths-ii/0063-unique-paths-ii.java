class Solution {
    // int count(int[][] dp, int[][] mat, int i, int j){
    //     if(i < 0 || j < 0) return 0;
    //     if(mat[i][j] == 1) return 0;
    //     if(i == 0 && j == 0) return 1;

    //     if(dp[i][j] != -1) return dp[i][j];

    //     int up = count(dp, mat, i-1, j);
    //     int left = count(dp, mat, i, j-1);

    //     return dp[i][j] = up + left;
    // }
    public int uniquePathsWithObstacles(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] dp = new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j] == 1) dp[i][j] = 0;
                else if(i == 0 && j == 0) dp[i][j] = 1;
                else{
                    int up = 0;
                    int left = 0;
                    if(i > 0) up = dp[i-1][j];
                    if(j > 0) left = dp[i][j-1];
                    dp[i][j] = up + left;
                }
            }
        }
        return dp[m-1][n-1];
    }
}