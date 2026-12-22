class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            }
            else {
                map.put(ch, 1);
            }
        }

        if(map.size() <= k) return 0;
        ArrayList<Integer> arr = new ArrayList<>(map.values());
        Collections.sort(arr);
        int count = 0;
        for(int i=0;i<map.size()-k;i++){
            count+= arr.get(i);
        }
        return count;
    }
}