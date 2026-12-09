class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        //create a 2d boolean array to store the true mappings

        boolean map[][] = new boolean[128][128];

        //now store the mappings and set it to true

        for(int i = 0; i < mappings.length; i++){
            char a = mappings[i][0];
            char b = mappings[i][1];

            map[a][b] = true;
        }

        //now iterate over the given s

        for(int i = 0; i <= s.length() - sub.length();i++){ //s.length - sub.length because the last substring will start from the subtraction of the other two

            int j = 0;

            while(j < sub.length()){
                char a = sub.charAt(j);
                char b = s.charAt(i+j);

                if(a != b && !map[a][b]){
                    break;
                }

                j++;
            }

            if(j == sub.length()){
                return true; //if you successfully found the correct mapping
            }
        }
        return false;
    }
}