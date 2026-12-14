class Solution {
    // public int f(int i, int j, int[][] matrix, int[][] dp){
    //     int m = matrix.length;
    //     int n = matrix[0].length;

    //     if(j < 0 || j >=n){
    //         return (int)1e9;
    //     }

    //     if(i==m-1){
    //         return matrix[i][j];
    //     }

    //     if(dp[i][j] != -1){
    //         return dp[i][j];
    //     }

    //     int down = matrix[i][j] + f(i+1, j, matrix, dp);
    //     int left = matrix[i][j] + f(i+1, j-1, matrix, dp);
    //     int right = matrix[i][j] + f(i+1, j+1, matrix, dp);

    //     return dp[i][j] = Math.min(down, Math.min(left, right));
    // }
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int[][] dp = new int[m][n];

        //base case: last row
        for(int j=0;j<n;j++){
            dp[m-1][j] = matrix[m-1][j];
        }

        //second last row to first row
        for(int i=m-2;i>=0;i--){
            for(int j=0;j<n;j++){
                int down = matrix[i][j] + dp[i+1][j];

                int left = Integer.MAX_VALUE;

                if(j-1 >= 0){
                    left = matrix[i][j] + dp[i+1][j-1];
                }

                int right = Integer.MAX_VALUE;

                if(j+1 < n){
                    right = matrix[i][j] + dp[i+1][j+1];
                }

                dp[i][j] = Math.min(down, Math.min(left,right));
            }
        }
        int ans = Integer.MAX_VALUE;

        for(int j=0;j<n;j++){
            ans = Math.min(ans, dp[0][j]);
        }

        return ans;
    }
}