class Solution {
    public long solve(int i, int canBuy, int[] prices, long[][] dp){
        //base case
        int n = prices.length;
        if(i == n) return 0;

        if(dp[i][canBuy] != -1) return dp[i][canBuy];

        if(canBuy == 1){
            long buy = -prices[i] + solve(i+1, 0, prices, dp);
            long skip = 0 + solve(i+1, 1, prices, dp);

            return dp[i][canBuy] = Math.max(buy, skip);
        }
        else{
            long sell = prices[i] + solve(i+1, 1, prices, dp);
            long hold = 0 + solve(i+1, 0, prices, dp);

            return dp[i][canBuy] = Math.max(sell, hold);
        }
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        long[][] dp = new long[n+1][2];

        for(int i = n-1;i>=0;i--){
            for(int j=0;j<=1;j++){
                //can buy
                long buy = -prices[i] + dp[i+1][0];
                long skip = 0 + dp[i+1][1];

                dp[i][1] = Math.max(buy, skip);

                //can't buy
                long sell = prices[i] + dp[i+1][1];
                long hold = 0 + dp[i+1][0];

                dp[i][0] = Math.max(sell, hold);
            }
        }

        return (int)dp[0][1];
    }
}