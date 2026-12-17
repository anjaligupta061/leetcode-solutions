class Solution {
    public int solve(int row, int i, int j, int[][] matrix, int[][][] dp) {
        int m = matrix.length;
        int n = matrix[0].length;

        //out of bounds
        if(i<0 || i>=n || j<0 || j>=n){
            return -1000000000;
        }

        if(dp[row][i][j] != -1){
            return dp[row][i][j];
        }

        //collect cherries
        int cherries = matrix[row][i];

        if(i != j) {
            cherries += matrix[row][j];
        }

        //Base case
        if(row == m-1) {
            return dp[row][i][j] = cherries;
        }

        int maxi = Integer.MIN_VALUE;

        for(int di = -1; di <= 1;di++){
            for(int dj = -1; dj <= 1; dj++){
                int ans = solve(row + 1, i+di,j+dj, matrix, dp);

                maxi = Math.max(maxi, ans);
            }
        }

        return dp[row][i][j] = cherries + maxi;
    }
    public int cherryPickup(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int[][][] dp = new int[m][n][n];

        for(int row = 0;row<m;row++){
            for(int i=0;i<n;i++){
                Arrays.fill(dp[row][i], -1);
            }
        }

        return solve(0,0,n-1,matrix, dp);
    }
}