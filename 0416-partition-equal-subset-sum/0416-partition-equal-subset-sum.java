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

        int[][] dp = new int[n][target+1];

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i], -1);
        }

        return solve(n-1,nums,target,dp);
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