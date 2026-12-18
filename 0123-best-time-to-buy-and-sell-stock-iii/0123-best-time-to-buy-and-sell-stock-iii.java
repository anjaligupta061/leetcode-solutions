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
        // int n = prices.length;

        // long[][][] dp = new long[n+1][2][3];

        // for(int i = n-1;i>=0;i--){
        //     for(int cap = 1;cap<=2;cap++){
        //         long buy = -prices[i] + dp[i+1][0][cap];
        //         long skip = 0 + dp[i+1][1][cap];

        //         dp[i][1][cap] = Math.max(buy, skip);

        //         long sell = prices[i] + dp[i+1][1][cap-1];
        //         long hold = 0 + dp[i+1][0][cap];

        //         dp[i][0][cap] = Math.max(sell, hold);
        //     }
        // }

        // return (int)dp[0][1][2];

        int n = prices.length;

        long[][]ahead = new long[2][3];

        for(int i = n-1;i>=0;i--){
            long[][]curr = new long[2][3];
            for(int cap = 1;cap<=2;cap++){
                long buy = -prices[i] + ahead[0][cap];
                long skip = 0 + ahead[1][cap];

                curr[1][cap] = Math.max(buy, skip);

                long sell = prices[i] + ahead[1][cap-1];
                long hold = 0 + ahead[0][cap];

                curr[0][cap] = Math.max(sell, hold);
            }
            ahead = curr;
        }

        return (int)ahead[1][2];
    }
}