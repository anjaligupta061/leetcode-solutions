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
        
        long[] ahead = new long[2];

        for(int i = n-1;i>=0;i--){
            long[] curr = new long[2];
                //can buy
            long buy = -prices[i] + ahead[0];
            long skip = 0 + ahead[1];

            curr[1] = Math.max(buy, skip);

            //can't buy
            long sell = prices[i] + ahead[1];
            long hold = 0 + ahead[0];

            curr[0] = Math.max(sell, hold);
            
            ahead = curr;
        }

        return (int)ahead[1];
    }
}