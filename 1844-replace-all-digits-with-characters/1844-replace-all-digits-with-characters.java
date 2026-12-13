class Solution {
    public char shift(char a, int b){
        return (char)(a+b);
    }
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);

        int n = str.length();

        for(int i = 1; i < n; i+=2){
            int b = str.charAt(i) - '0';

            char ch = shift(str.charAt(i-1), b);

            str.setCharAt(i, ch);
        }

        return str.toString();
    }
}