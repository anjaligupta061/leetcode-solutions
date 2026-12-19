class Solution {
    public boolean solve(int i, int[] nums, int target, int[][] dp){
        if(target == 0) return true;
        if(i == 0) return (nums[0] == target);
        if(dp[i][target] != -1) return dp[i][target] == 1;

        boolean skip = solve(i-1,nums,target,dp);
        boolean take = false;
        if(nums[i] <= target) take = solve(i-1,nums,target-nums[i],dp);

        boolean ans = skip || take;
        dp[i][target] = ans ? 1 : 0;

        return ans;
    }
    public boolean isSubsetSum(int[] nums, int target){
        int n = nums.length;

        // boolean[][] dp = new boolean[n][target+1];

        // for(int i=0;i<n;i++){
        //     dp[i][0] = true;
        // }

        // if(nums[0] <= target){
        //     dp[0][nums[0]] = true;
        // }

        // for(int i=1;i<n;i++){
        //     for(int k=1;k<=target;k++){
        //         boolean skip = dp[i-1][k];
        //         boolean take = false;
        //         if(nums[i] <= k) take = dp[i-1][k-nums[i]];

        //         dp[i][k] = skip || take;
        //     }
        // }
        // return dp[n-1][target];

        boolean[] prev = new boolean[target+1];

        prev[0] = true;

        if(nums[0] <= target){
            prev[nums[0]] = true;
        }

        for(int i=1;i<n;i++){

            boolean[] curr = new boolean[target+1];
            curr[0] = true;

            for(int k=1;k<=target;k++){
                boolean skip = prev[k];
                boolean take = false;
                if(nums[i] <= k) take = prev[k-nums[i]];

                curr[k] = skip || take;
            }
            prev = curr;
        }
        return prev[target];
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;

        int totalSum = 0;

        for(int i=0;i<n;i++){
            totalSum += nums[i];
        }

        if(totalSum % 2 != 0) return false;

        return(isSubsetSum(nums, totalSum/2));
    }
}