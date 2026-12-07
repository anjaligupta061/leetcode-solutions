class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();

        int count = 0;
        for(int i=0;i<arr.length;i++){

            if(arr[i]=='H'){
                //already bucket on left
                if(i>0 && arr[i-1]=='B') continue;

                //place bucket on right
                if(i+1 < arr.length && arr[i+1] == '.'){
                    arr[i+1] = 'B';
                    count++;
                }

                //place bucket on left
                else if(i > 0 && arr[i-1] == '.'){
                    arr[i-1] = 'B';
                    count++;
                }

                //impossible
                else{
                    return -1;
                }
            }
        }
        return count;
    }
}