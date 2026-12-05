class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();

        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);

            if(ans.length() > 0){
                char top = ans.charAt(ans.length()-1);
                int dif = Math.abs(c-top);

                if(dif == 1 || dif == 25){
                    ans.deleteCharAt(ans.length()-1);
                    continue;
                }
            }
            ans.append(c);
        }
        return ans.toString();
    }
}