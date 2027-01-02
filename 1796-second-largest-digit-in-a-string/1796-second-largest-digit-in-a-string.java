class Solution {
    public int solve(List<Integer> arr){
        int n = arr.size();
        int mx = -1;
        int smx = -1;

        for(int i=0;i<n;i++){
            if(mx < arr.get(i)){
                smx = mx;
                mx = arr.get(i);
            }
            else if(arr.get(i) < mx && arr.get(i) > smx) smx = arr.get(i);
        }

        return smx;
    }
    public int secondHighest(String s) {
        int n = s.length();

        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9'){
                arr.add(ch - '0');
            }
        }

        return solve(arr);
    }
}