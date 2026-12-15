class Solution {
    // public int f(int i, int j, List<List<Integer>> arr, int[][] dp) {
    //     int n = arr.size();
    //     // Base Case
    //     if(i == n-1) {
    //         return arr.get(i).get(j);
    //     }
    //     if(dp[i][j] != -1) return dp[i][j];
    //     // Down movement
    //     int down = arr.get(i).get(j) + f(i+1, j, arr,dp);
    //     // Diagonal movement
    //     int dg = arr.get(i).get(j) + f(i+1, j+1, arr,dp);
    //     return dp[i][j] = Math.min(down, dg);
    // }

    public int minimumTotal(List<List<Integer>> arr) {
        int n = arr.size();
        int[][] dp = new int[n][n];

        for(int j=0;j<n;j++){
            dp[n-1][j] = arr.get(n-1).get(j);
        }
        
        for(int i=n-2;i>=0;i--){
            for(int j=0;j<=i;j++){
                int down = dp[i+1][j];
                int dg = dp[i+1][j+1];

                dp[i][j] = arr.get(i).get(j) + Math.min(down, dg);
            }
        }

        return dp[0][0];
    }
}
