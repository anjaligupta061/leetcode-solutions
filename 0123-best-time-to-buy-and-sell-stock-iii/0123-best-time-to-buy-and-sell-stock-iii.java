class Solution {
    public long solve(int i, int canBuy, int cap, int[] prices, long[][][] dp){
        int n = prices.length;

        if(i==n || cap == 0){
            return 0;
        }

        if(dp[i][canBuy][cap] != -1) return dp[i][canBuy][cap];

        if(canBuy == 1){
            long buy = -prices[i] + solve(i+1,0,cap,prices, dp);
            long skip = 0 + solve(i+1,1,cap,prices, dp);

            return dp[i][canBuy][cap] = Math.max(buy, skip);
        }
        else{
            long sell = prices[i] + solve(i+1,1,cap-1,prices, dp);
            long hold = 0 + solve(i+1,0,cap,prices, dp);

            return dp[i][canBuy][cap] = Math.max(sell, hold);
        }
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;

        long[][][] dp = new long[n+1][2][3];

        for(int i=0;i<n;i++){
            for(int canBuy = 0;canBuy<2;canBuy++){
                Arrays.fill(dp[i][canBuy], -1);
            }
        }

        return (int)solve(0,1,2,prices,dp);
    }
}