class Solution {
    public long f(int i, int canBuy, int cap, int[] arr, long[][][] dp){
        int n = arr.length;
        if(i == n || cap == 0) return 0;

        if(dp[i][canBuy][cap] !=-1) return dp[i][canBuy][cap];

        if(canBuy == 1){
            long buy = -arr[i] + f(i+1,0,cap,arr, dp);
            long skip = 0 + f(i+1,1,cap,arr, dp);
            return dp[i][canBuy][cap] = Math.max(buy, skip);
        }
        else{
            long sell = arr[i] + f(i+1,1,cap-1,arr, dp);
            long hold = 0 + f(i+1,0,cap,arr, dp);
            return dp[i][canBuy][cap] = Math.max(sell, hold);
        }
    }
    public int maxProfit(int k, int[] arr) {
        int n = arr.length;

    //     long[][][] dp = new long[n+1][2][k+1];

    //    for(int i=n-1;i>=0;i--){
    //         for(int cap = 1;cap<=k;cap++){
    //             long buy = -arr[i] + dp[i+1][0][cap];
    //             long skip = 0 + dp[i+1][1][cap];
    //             dp[i][1][cap] = Math.max(buy, skip);

    //             long sell = arr[i] + dp[i+1][1][cap-1];
    //             long hold = 0 + dp[i+1][0][cap];
    //             dp[i][0][cap] = Math.max(sell, hold);
    //         }
    //     }

    //     return (int)dp[0][1][k];

        long[][] ahead = new long[2][k+1];
 
        for(int i=n-1;i>=0;i--){
            long[][] curr = new long[2][k+1];

            for(int cap = 1;cap<=k;cap++){
                long buy = -arr[i] + ahead[0][cap];
                long skip = 0 + ahead[1][cap];
                curr[1][cap] = Math.max(buy, skip);

                long sell = arr[i] + ahead[1][cap-1];
                long hold = 0 + ahead[0][cap];
                curr[0][cap] = Math.max(sell, hold);
            }
            ahead = curr;
        }

        return (int)ahead[1][k];
    }
}