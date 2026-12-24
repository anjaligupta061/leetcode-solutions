class Solution {
    public int solve(int i, int[] coins, int amount, int[][] dp){
        if(i==0){
            if(amount % coins[i] == 0) return amount/coins[i];
            else return (int)1e9;
        }
        if(dp[i][amount] != -1) return dp[i][amount];
        int skip = 0 + solve(i-1,coins,amount,dp);
        int pick = (int)1e9;
        if(coins[i] <= amount) pick = 1+solve(i,coins,amount-coins[i],dp);
        return dp[i][amount] = Math.min(skip,pick);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i], -1);
        }
        long ans = solve(n-1,coins,amount,dp);
        if(ans >= (int)1e9) return -1;
        return (int)ans;
    }
}