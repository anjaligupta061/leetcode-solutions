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
        long[][] dp = new long[n][2];

        for(int i = 0;i<n;i++){
            Arrays.fill(dp[i], -1);
        }
        return (int)solve(0,1,prices, dp);
    }
}