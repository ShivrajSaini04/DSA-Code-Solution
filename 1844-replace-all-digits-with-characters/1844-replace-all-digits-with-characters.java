class Solution {
    public String replaceDigits(String s) {
        int n = s.length();

        StringBuilder str = new StringBuilder();

        for(int i = 1; i<n; i+=2){
            int num = s.charAt(i) - '0';
            char shift = (char) (s.charAt(i-1) + num);
            str.append(s.charAt(i-1));
            str.append(shift);
        }

         if (n % 2 != 0) {
            str.append(s.charAt(n-1));
        }

        return str.toString();
    }
}