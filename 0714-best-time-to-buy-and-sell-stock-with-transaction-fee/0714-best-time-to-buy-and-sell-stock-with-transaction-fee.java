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

        long[][] dp = new long[n][2];

        for(int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return (int)f(0, 1, fee, arr, dp);
    }
}