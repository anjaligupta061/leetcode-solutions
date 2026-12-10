class Solution {
    public int[] arrayChange(int[] nums, int[][] arr) {
        int n = nums.length;
        int m = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0;i<n;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<m;i++){
            int old = arr[i][0];
            int newVal = arr[i][1];

            int idx = map.get(old);
            map.remove(old);

            map.put(newVal, idx);
        }

        for(int key : map.keySet()){
            nums[map.get(key)] = key;
        }

        return nums;
    }
}