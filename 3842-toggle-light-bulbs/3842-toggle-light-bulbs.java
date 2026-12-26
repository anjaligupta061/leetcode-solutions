class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> arr = new ArrayList<>();
        int n = bulbs.size();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(bulbs.get(i))){
                map.put(bulbs.get(i),(map.get(bulbs.get(i))+1));
            }
            else{
                map.put(bulbs.get(i),1);
            }
        }
        for(int key : map.keySet()){
            if(map.get(key) % 2!=0){
                arr.add(key);
            }
        }
        Collections.sort(arr);
        return arr;
    }
}