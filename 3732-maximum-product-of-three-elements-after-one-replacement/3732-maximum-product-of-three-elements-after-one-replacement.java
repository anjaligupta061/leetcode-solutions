class Solution {
    public long maxProduct(int[] nums) {
        int mx = 0;
        int smx = 0;

        for(int i = 0; i < nums.length; i++) {

            int x = Math.abs(nums[i]);

            if(x > mx) {
                smx = mx;
                mx = x;
            }
            else if(x > smx) {
                smx = x;
            }
        }

        return (long) mx * smx * 100000;
    }
}