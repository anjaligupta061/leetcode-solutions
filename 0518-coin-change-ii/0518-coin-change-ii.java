class Solution {
    public  int solve(int i, int[] coins, int amount, int[][] dp){
        if(amount == 0) return 1;

        if(i==0){
            return (amount % coins[0] == 0) ? 1 : 0;
        }

        if(dp[i][amount] != -1) return dp[i][amount];
        int skip = solve(i-1,coins,amount,dp);
        int pick = 0;
        if(coins[i] <= amount) pick = solve(i,coins,amount-coins[i],dp);
        return dp[i][amount] = pick + skip;
    }
    public int change(int amount, int[] coins) {
        int n = coins.length;
        // int[][] dp = new int[n][amount+1];
        // for(int sum=0;sum<=amount;sum++){
        //     if(sum % coins[0] == 0){
        //         dp[0][sum] = 1;
        //     }
        //     else{
        //         dp[0][sum] = 0;
        //     }
        // }

        // for(int i=1;i<n;i++){
        //     for(int sum=0;sum<=amount;sum++){
        //         int skip = dp[i-1][sum];
        //         int pick = 0;
        //         if(coins[i] <= sum) pick = dp[i][sum-coins[i]];
        //         dp[i][sum] = skip + pick;
        //     }
        // }
        // return dp[n-1][amount];
        int[] prev = new int[amount+1];
        
        for(int sum=0;sum<=amount;sum++){
            if(sum % coins[0] == 0){
                prev[sum] = 1;
            }
            else{
                prev[sum] = 0;
            }
        }

        for(int i=1;i<n;i++){
            int[] curr = new int[amount+1];
            for(int sum=0;sum<=amount;sum++){
                int skip = prev[sum];
                int pick = 0;
                if(coins[i] <= sum) pick = curr[sum-coins[i]];
                curr[sum] = skip + pick;
            }
            prev = curr;
        }
        return prev[amount];
    }
}