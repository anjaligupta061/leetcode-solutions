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
        // int n = coins.length;
        // int[][] dp = new int[n][amount+1];
        
        // for(int target=0;target<=amount;target++){
        //     if(target % coins[0] == 0){
        //         dp[0][target] = target/coins[0];
        //     }
        //     else{
        //         dp[0][target] = (int)1e9;
        //     }
        // }

        // for(int i=1;i<n;i++){
        //     for(int target=0;target<=amount;target++){
        //         int skip = 0 + dp[i-1][target];
        //         int pick = (int)1e9;
        //         if(coins[i] <= target) pick = 1+ dp[i][target-coins[i]];
        //         dp[i][target] = Math.min(skip,pick);
        //     }
        // }

        // int ans = dp[n-1][amount];
        // if(ans >= (int)1e9) return -1;
        // return ans;

        int n = coins.length;
        int[] prev = new int[amount+1];
        
        for(int target=0;target<=amount;target++){
            if(target % coins[0] == 0){
                prev[target] = target/coins[0];
            }
            else{
                prev[target] = (int)1e9;
            }
        }

        for(int i=1;i<n;i++){

            int[] curr = new int[amount+1];

            for(int target=0;target<=amount;target++){
                int skip = 0 + prev[target];
                int pick = (int)1e9;
                if(coins[i] <= target) pick = 1+ curr[target-coins[i]];
                curr[target] = Math.min(skip,pick);
            }

            prev = curr;
        }

        int ans = prev[amount];
        if(ans >= (int)1e9) return -1;
        return ans;
    }
}