class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int totalSum = 0;

        for(int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        if(Math.abs(target) > totalSum) return 0;

        if((totalSum + target) % 2 != 0) return 0;

        int requiredSum = (totalSum + target) / 2;

        int[] dp = new int[requiredSum + 1];

        dp[0] = 1;

        for(int i = 0; i < n; i++) {
            for(int sum = requiredSum; sum >= 0; sum--) {

                if(nums[i] <= sum) {
                    dp[sum] += dp[sum - nums[i]];
                }
            }
        }

        return dp[requiredSum];
    }
}