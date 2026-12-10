class Solution {
    public int robb(int[] nums) {
        int n = nums.length;
        int prev2 = 0;
        int prev1 = nums[0];

        for(int i = 1; i < n; i++) {
            int take = nums[i];
            if(i > 1) take += prev2;
            int skip = 0 + prev1;

            int curr = Math.max(take, skip);

            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
    public int rob(int[] nums) {
        int n = nums.length;

        if(n==1) return nums[0];

        int[] temp1 = new int[n-1];
        int[] temp2 = new int[n-1];

        for(int i=0;i<n;i++){
            if(i != 0) temp1[i-1] = nums[i];
            if(i != n-1) temp2[i] = nums[i];
        }

        return Math.max(robb(temp1), robb(temp2));
    }
}