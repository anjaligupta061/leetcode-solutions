class Solution {
    public long f(int i, int canBuy, int[] prices, long[][] dp) {
        int n = prices.length;

        if(i >= n) return 0;

        if(dp[i][canBuy]!=-1) return dp[i][canBuy];

        if(canBuy == 1) {
            long buy = -prices[i] + f(i+1, 0, prices,dp);
            long skip = f(i+1, 1, prices,dp);

            return dp[i][canBuy] = Math.max(buy, skip);
        }
        else {
            long sell = prices[i] + f(i+2, 1, prices,dp);
            long hold = f(i+1, 0, prices,dp);

            return dp[i][canBuy] =  Math.max(sell, hold);
        }
    }

    public int maxProfit(int[] prices) {
        int n = prices.length;
        // long[][] dp = new long[n+2][2];

        // for(int i=n-1;i>=0;i--){
        //     long buy = -prices[i] + dp[i+1][0];
        //     long skip = dp[i+1][1];

        //     dp[i][1] = Math.max(buy, skip);

        //     long sell = prices[i] + dp[i+2][1];
        //     long hold = dp[i+1][0];

        //     dp[i][0] = Math.max(sell, hold);
        // }

        // return (int)dp[0][1];

        long[] ahead = new long[2];
        long[] ahead2 = new long[2];

        for(int i=n-1;i>=0;i--){
            long[] curr = new long[2];
            long buy = -prices[i] + ahead[0];
            long skip = ahead[1];

            curr[1] = Math.max(buy, skip);

            long sell = prices[i] + ahead2[1];
            long hold = ahead[0];

            curr[0] = Math.max(sell, hold);

            ahead2 = ahead;
            ahead = curr;
        }

        return (int)ahead[1];
    }
}