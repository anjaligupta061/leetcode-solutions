class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder st = new StringBuilder();
        for(String word : words){
            st.append(word);

            if(st.length() > s.length()){
                return false;
            }

            if(st.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}