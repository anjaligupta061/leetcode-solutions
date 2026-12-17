class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        //initialise
        for(int i=0;i<n;i++){
            left[i] = 2;
            right[i] = 2;
        }

        left[0] = 1;
        right[n-1] = 1;

        //left to right
        for(int i=2;i<n;i++){
            if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]){
                left[i] = left[i-1] + 1;
            }
        }

        //right to left
        for(int i=n-3;i>=0;i--){
            if(nums[i+1] - nums[i] == nums[i+2] - nums[i+1]){
                right[i] = right[i+1] + 1;
            }
        }

        int ans = Math.max(left[n-2], right[1]) + 1;

        for(int i=1;i<n-1;i++){
            int dif = nums[i+1] - nums[i-1];

            int cur = Math.max(left[i-1], right[i+1]) + 1;

            if(dif % 2 == 0){
                int d = dif / 2;

                int x = 1;
                int y = 1;

                if(i> 1 && nums[i-1] - nums[i-2] == d){
                    x=left[i-1];
                }

                if(i+2<n && nums[i+2] - nums[i+1] == d){
                    y = right[i+1];
                }

                cur = Math.max(cur,x+y+1);
            }

            ans = Math.max(ans, cur);
        }

        return ans;
    }
}