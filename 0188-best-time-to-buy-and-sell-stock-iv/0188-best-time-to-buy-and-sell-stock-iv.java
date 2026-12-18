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

        long[][][] dp = new long[n+1][2][k+1];

        for(int i=0;i<n;i++){
            for(int canBuy=0;canBuy<2;canBuy++){
                Arrays.fill(dp[i][canBuy], -1);
            }
        }
        return (int)f(0,1,k,arr,dp);
    }
}