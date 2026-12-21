class Solution {
    public int lastStoneWeightII(int[] arr) {
        int n = arr.length;
        int totalSum = 0;
        
        for(int i=0;i<n;i++){
            totalSum+= arr[i];
        }

        int halfSum = totalSum/2;
        int[] dp = new int[halfSum+1];
        for(int target=0;target<=halfSum;target++){
            if(arr[0] <= target){
                dp[target] = arr[0];
            }
        }

        for(int i=1;i<n;i++){
            for(int target=halfSum;target >= 0;target--){
                int skip = dp[target];
                int pick = 0;
                if(arr[i] <= target){
                    pick = arr[i] + dp[target-arr[i]];
                }
                dp[target] = Math.max(pick, skip);
            }
        }
        int bestSum = dp[halfSum];
        int otherSum = totalSum - bestSum;
        return Math.abs(otherSum- bestSum);
    }
}