class Solution {
    int f(int[] nums, int i, int[] dp){
        if(i==0) return nums[0];
        if(i<0) return 0;

        if(dp[i] != -1) return dp[i];

        int take = nums[i] + f(nums, i-2, dp);

        int skip = 0 + f(nums,i-1, dp);

        return dp[i] = Math.max(skip, take);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int prev2 = 0;
        int prev1 = nums[0];

        for(int i=1;i<n;i++){
            int take = nums[i];

            if(i>1) take+=prev2;

            int skip = 0 + prev1;

            int curr = Math.max(take, skip);

            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}