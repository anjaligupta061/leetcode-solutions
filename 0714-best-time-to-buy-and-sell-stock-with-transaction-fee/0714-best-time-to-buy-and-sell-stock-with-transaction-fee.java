class Solution {
    public long f(int i, int canBuy, int fee, int[] arr, long[][] dp) {
        int n = arr.length;

        if(i == n) return 0;

        if(dp[i][canBuy] != -1) return dp[i][canBuy];

        if(canBuy == 1) {
            long buy = -arr[i] + f(i+1, 0, fee, arr, dp);
            long skip = f(i+1, 1, fee, arr, dp);

            return dp[i][canBuy] = Math.max(buy, skip);
        }
        else {
            long sell = (arr[i] - fee) + f(i+1, 1, fee, arr, dp);
            long hold = f(i+1, 0, fee, arr, dp);

            return dp[i][canBuy] = Math.max(sell, hold);
        }
    }

    public int maxProfit(int[] arr, int fee) {
        int n = arr.length;

        // long[][] dp = new long[n+1][2];

        // for(int i = n-1; i >= 0; i--) {

        // // canBuy = 1
        //     long buy = -arr[i] + dp[i+1][0];
        //     long skip = dp[i+1][1];

        //     dp[i][1] = Math.max(buy, skip);

        //     // canBuy = 0
        //     long sell = (arr[i] - fee) + dp[i+1][1];
        //     long hold = dp[i+1][0];

        //     dp[i][0] = Math.max(sell, hold);
        // }

        // return (int)dp[0][1];

        long[] ahead = new long[2];

        for(int i = n-1; i >= 0; i--) {

            long[] curr = new long[2];

            // canBuy = 1
            long buy = -arr[i] + ahead[0];
            long skip = ahead[1];

            curr[1] = Math.max(buy, skip);

            // canBuy = 0
            long sell = (arr[i] - fee) + ahead[1];
            long hold = ahead[0];

            curr[0] = Math.max(sell, hold);

            ahead = curr;
        }

        return (int)ahead[1];
    }
}